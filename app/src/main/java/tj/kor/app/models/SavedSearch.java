package tj.kor.app.models;

public class SavedSearch {

    private String id;
    private String userId;
    private String title;
    private String keyword;
    private String city;
    private String category;
    private double minSalary;
    private double maxSalary;
    private long createdAt;
    private boolean notificationsEnabled;

    public SavedSearch() {
    }

    public SavedSearch(String id, String userId, String title,
                       String keyword, String city, String category,
                       double minSalary, double maxSalary,
                       long createdAt, boolean notificationsEnabled) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.keyword = keyword;
        this.city = city;
        this.category = category;
        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
        this.createdAt = createdAt;
        this.notificationsEnabled = notificationsEnabled;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getMinSalary() { return minSalary; }
    public void setMinSalary(double minSalary) { this.minSalary = minSalary; }

    public double getMaxSalary() { return maxSalary; }
    public void setMaxSalary(double maxSalary) { this.maxSalary = maxSalary; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    public boolean isNotificationsEnabled() {
        return notificationsEnabled;
    }

    public void setNotificationsEnabled(boolean notificationsEnabled) {
        this.notificationsEnabled = notificationsEnabled;
    }
}
