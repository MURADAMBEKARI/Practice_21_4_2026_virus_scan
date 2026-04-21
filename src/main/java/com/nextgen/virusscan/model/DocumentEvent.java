package com.nextgen.virusscan.model;



public class DocumentEvent {
    private String documentId;
    private int version;
    private String tenantId;
    private String objectName;
    private String bucketName;
	public String getDocumentId() {
		return documentId;
	}
	public void setDocumentId(String documentId) {
		this.documentId = documentId;
	}
	public int getVersion() {
		return version;
	}
	public void setVersion(int version) {
		this.version = version;
	}
	public String getTenantId() {
		return tenantId;
	}
	public void setTenantId(String tenantId) {
		this.tenantId = tenantId;
	}
	public String getObjectName() {
		return objectName;
	}
	public void setObjectName(String objectName) {
		this.objectName = objectName;
	}
	public String getBucketName() {
		return bucketName;
	}
	public void setBucketName(String bucketName) {
		this.bucketName = bucketName;
	}
	@Override
	public String toString() {
		return "DocumentEvent [documentId=" + documentId + ", version=" + version + ", tenantId=" + tenantId
				+ ", objectName=" + objectName + ", bucketName=" + bucketName + "]";
	}
    
    
    
    
    
}
