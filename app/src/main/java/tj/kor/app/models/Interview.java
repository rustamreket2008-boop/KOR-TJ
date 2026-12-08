package tj.kor.app.models;

public class Interview {

    private String id;
    private String jobId;
    private String companyId;
    private String applicantId;
    private String applicantName;
    private String companyName;
    private String title;
    private String date;
    private String time;
    private String location;
    private String meetingLink;
    private String status;
    private String notes;
    private long createdAt;

    public Interview() {
    }

    public Interview(String id, String jobId, String companyId,
                     String applicantId, String applicantName,
                     String companyName, String title,
                     String date, String time, String location,
                     String meetingLink, String status,
                     String notes, long createdAt) {
        this.id = id;
        this.jobId = jobId;
        this.companyId = companyId;
        this.applicantId = applicantId;
        this.applicantName = applicantName;
        this.companyName = companyName;
        this.title = title;
        this.date = date;
        this.time = time;
        this.location = location;
        this.meetingLink = meetingLink;
        this.status = status;
        this.notes = notes;
        this.createdAt = createdAt;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }

    public String getCompanyId() { return companyId; }
    public void setCompanyId(String companyId) { this.companyId = companyId; }

    public String getApplicantId() { return applicantId; }
    public void setApplicantId(String applicantId) { this.applicantId = applicantId; }

    public String getApplicantName() { return applicantName; }
    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getMeetingLink() { return meetingLink; }
    public void setMeetingLink(String meetingLink) { this.meetingLink = meetingLink; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
}
