package tj.kor.app.models;

public class Job {

    private String title;
    private String company;
    private String city;
    private String salary;
    private String type;
    private String description;

    public Job() {
    }

    public Job(String title, String company,
               String city, String salary,
               String type, String description) {

        this.title = title;
        this.company = company;
        this.city = city;
        this.salary = salary;
        this.type = type;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }

    public String getCompany() {
        return company;
    }

    public String getCity() {
        return city;
    }

    public String getSalary() {
        return salary;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
