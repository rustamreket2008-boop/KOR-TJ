package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Application;

public class ApplicationRepository {

    private static final List<Application> applications =
            new ArrayList<>();

    private ApplicationRepository() {
    }

    public static void addApplication(Application application) {
        if (application != null) {
            applications.add(application);
        }
    }

    public static List<Application> getAllApplications() {
        return new ArrayList<>(applications);
    }

    public static List<Application> getApplicationsByUser(String userId) {
        List<Application> result = new ArrayList<>();

        if (userId == null) return result;

        for (Application application : applications) {
            if (userId.equals(application.getUserId())) {
                result.add(application);
            }
        }

        return result;
    }

    public static void updateStatus(String applicationId, String status) {
        if (applicationId == null || status == null) return;

        for (Application application : applications) {
            if (applicationId.equals(application.getId())) {
                application.setStatus(status);
                return;
            }
        }
    }

    public static void clearApplications() {
        applications.clear();
    }

    public static int getApplicationCount() {
        return applications.size();
    }
}
