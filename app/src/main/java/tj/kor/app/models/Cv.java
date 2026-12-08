package tj.kor.app.models;

public class Cv {

    private String id;
    private String userId;
    private String fullName;
    private String profession;
    private String phone;
    private String email;
    private String city;
    private String education;
    private String experience;
    private String skills;
    private String about;
    private String portfolioUrl;
    private long updatedAt;
    private boolean isPublic;

    public Cv() {
    }

    public Cv(String id, String userId, String fullName,
              String profession, String phone, String email,
              String city, String education, String experience,
              String skills, String about, String portfolioUrl,
              long updatedAt, boolean isPublic) {
        this.id = id;
        this.userId = userId;
        this.fullName = fullName;
        this.profession = profession;
        this.phone = phone;
        this.email = email;
        this.city = city;
        this.education = education;
        this.experience = experience;
        this.skills = skills;
        this.about = about;
        this.portfolioUrl = portfolioUrl;
        this.updatedAt = updatedAt;
        this.isPublic = isPublic;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getProfession() { return profession; }
    public void setProfession(String profession) { this.profession = profession; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getAbout() { return about; }
    public void setAbout(String about) { this.about = about; }

    public String getPortfolioUrl() { return portfolioUrl; }
    public void setPortfolioUrl(String portfolioUrl) { this.portfolioUrl = portfolioUrl; }

    public long getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(long updatedAt) { this.updatedAt = updatedAt; }

    public boolean isPublic() { return isPublic; }
    public void setPublic(boolean isPublic) { this.isPublic = isPublic; }
}
