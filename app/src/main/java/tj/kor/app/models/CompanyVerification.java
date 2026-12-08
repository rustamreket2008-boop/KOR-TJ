package tj.kor.app.models;

public class CompanyVerification {

    private String id;
    private String companyId;
    private String companyName;
    private String ownerId;
    private String documentUrl;
    private String registrationNumber;
    private String contactPhone;
    private String status;
    private String adminNote;
    private long submittedAt;
    private long reviewedAt;

    public CompanyVerification() {
    }

    public CompanyVerification(String id, String companyId,
                               String companyName, String ownerId,
                               String documentUrl, String registrationNumber,
                               String contactPhone, String status,
                               String adminNote, long submittedAt,
                               long reviewedAt) {
        this.id = id;
        this.companyId = companyId;
        this.companyName = companyName;
        this.ownerId = ownerId;
        this.documentUrl = documentUrl;
        this.registrationNumber = registrationNumber;
        this.contactPhone = contactPhone;
        this.status = status;
        this.adminNote = adminNote;
        this.submittedAt = submittedAt;
        this.reviewedAt = reviewedAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCompanyId() { return companyId; }
    public void setCompanyId(String companyId) { this.companyId = companyId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getOwnerId() { return ownerId; }
    public void setOwnerId(String ownerId) { this.ownerId = ownerId; }

    public String getDocumentUrl() { return documentUrl; }
    public void setDocumentUrl(String documentUrl) { this.documentUrl = documentUrl; }

    public String getRegistrationNumber() { return registrationNumber; }
    public void setRegistrationNumber(String registrationNumber) { this.registrationNumber = registrationNumber; }

    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAdminNote() { return adminNote; }
    public void setAdminNote(String adminNote) { this.adminNote = adminNote; }

    public long getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(long submittedAt) { this.submittedAt = submittedAt; }

    public long getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(long reviewedAt) { this.reviewedAt = reviewedAt; }
}
