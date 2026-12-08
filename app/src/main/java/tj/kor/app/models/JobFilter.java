package tj.kor.app.models;

public class JobFilter {

    private String keyword;
    private String city;
    private String category;
    private String jobType;
    private double minSalary;
    private double maxSalary;
    private boolean verifiedOnly;

    public JobFilter() {
        this.keyword = "";
        this.city = "";
        this.category = "";
        this.jobType = "";
        this.minSalary = 0;
        this.maxSalary = 0;
        this.verifiedOnly = false;
    }

    public JobFilter(String keyword, String city,
                     String category, String jobType,
                     double minSalary, double maxSalary,
                     boolean verifiedOnly) {
        this.keyword = keyword;
        this.city = city;
        this.category = category;
        this.jobType = jobType;
        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
        this.verifiedOnly = verifiedOnly;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public double getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(double minSalary) {
        this.minSalary = minSalary;
    }

    public double getMaxSalary() {
        return maxSalary;
    }

    public void setMaxSalary(double maxSalary) {
        this.maxSalary = maxSalary;
    }

    public boolean isVerifiedOnly() {
        return verifiedOnly;
    }

    public void setVerifiedOnly(boolean verifiedOnly) {
        this.verifiedOnly = verifiedOnly;
    }
}
