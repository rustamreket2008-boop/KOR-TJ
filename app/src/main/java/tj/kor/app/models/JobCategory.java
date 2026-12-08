package tj.kor.app.models;

public class JobCategory {

    private String id;
    private String name;
    private String description;
    private String icon;
    private int jobCount;

    public JobCategory() {
    }

    public JobCategory(String id,
                       String name,
                       String description,
                       String icon,
                       int jobCount) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.jobCount = jobCount;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public int getJobCount() {
        return jobCount;
    }

    public void setJobCount(int jobCount) {
        this.jobCount = jobCount;
    }
}
