package com.nextgen.virusscan.consumer;


/**
 * 
 */
/**
 * @author CMJL-Murad Ambekari
 *
 */

import java.io.InputStream;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.nextgen.virusscan.model.DocumentEventDto;
import com.nextgen.virusscan.model.DocumentVersion;
import com.nextgen.virusscan.respository.DocumentVersionRepository;
import com.nextgen.virusscan.service.DocumentMongoService;
import com.nextgen.virusscan.service.MinioService;
import com.nextgen.virusscan.service.VirusScanService;
 
@Service
public class DocumentScanConsumer {
 
    @Autowired
    private MinioService minioService;
 
    @Autowired
    private VirusScanService virusScanService;
    
    @Autowired
    private DocumentMongoService documentMongoService;
 
    @Autowired
    private DocumentVersionRepository versionRepository;
 
//    @KafkaListener(topics = "document-events", groupId = "scan-group")
//    public void consume(DocumentVersion event) {
    	
    	
    @KafkaListener(topics = "document-events", groupId = "scan-group")
    public void consume(DocumentEventDto event) {
    	
	    System.out.println("Received: " + event);



        try {
            System.err.println("insideVirusScan: " + event);

            // 1. Download file from MinIO
            InputStream inputStream = minioService.getFile(event.getObjectName());

            // 2. Scan file
            boolean isClean = virusScanService.scan(inputStream);

            System.out.println("Scan result: " + isClean);

            // 3. Find Mongo record
            Optional<DocumentVersion> optional =
                    documentMongoService.findByTenantIdAndDocumentIdAndVersion(
                            event.getTenantId(),
                            event.getDocumentId(),
                            event.getVersion()
                    );

            if (optional.isPresent()) {

                DocumentVersion v = optional.get();

                if (isClean) {
                    v.setScanStatus("CLEAN");
                    v.setOcrStatus("Clean");
                } else {
                    v.setScanStatus("INFECTED");
                    v.setOcrStatus("Infected");
                }

                versionRepository.save(v);

                System.out.println("Updated Document: " + v);

            } else {
                System.out.println("❌ Document NOT FOUND: "
                        + event.getDocumentId());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
