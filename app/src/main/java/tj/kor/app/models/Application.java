package tj.kor.app.models;

public class Application {

    private String id;
    private String jobId;
    private String userId;
    private String jobTitle;
    private String companyName;
    private String status;
    private String message;
    private String date;

    public Application() {
    }

    public Application(String id, String jobId,
                       String userId, String jobTitle,
                       String companyName, String status,
                       String message, String date) {
        this.id = id;
        this.jobId = jobId;
        this.userId = userId;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.status = status;
        this.message = message;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getJobId() {
        return jobId;
    }

    public String getUserId() {
        return userId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getDate() {
        return date;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
