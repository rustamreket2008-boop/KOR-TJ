package tj.kor.app.models;

public class JobStatistics {

    private String jobId;
    private int views;
    private int applications;
    private int favorites;
    private int acceptedApplications;
    private int rejectedApplications;

    public JobStatistics() {
    }

    public JobStatistics(String jobId,
                         int views,
                         int applications,
                         int favorites,
                         int acceptedApplications,
                         int rejectedApplications) {

        this.jobId = jobId;
        this.views = views;
        this.applications = applications;
        this.favorites = favorites;
        this.acceptedApplications = acceptedApplications;
        this.rejectedApplications = rejectedApplications;
    }

    public String getJobId() {
        return jobId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public int getApplications() {
        return applications;
    }

    public void setApplications(int applications) {
        this.applications = applications;
    }

    public int getFavorites() {
        return favorites;
    }

    public void setFavorites(int favorites) {
        this.favorites = favorites;
    }

    public int getAcceptedApplications() {
        return acceptedApplications;
    }

    public void setAcceptedApplications(int acceptedApplications) {
        this.acceptedApplications = acceptedApplications;
    }

    public int getRejectedApplications() {
        return rejectedApplications;
    }

    public void setRejectedApplications(int rejectedApplications) {
        this.rejectedApplications = rejectedApplications;
    }
}
