package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Job;

public class JobRepository {

    private static final List<Job> jobs = new ArrayList<>();

    private JobRepository() {
    }

    public static void addJob(Job job) {
        if (job != null) {
            jobs.add(job);
        }
    }

    public static List<Job> getAllJobs() {
        return new ArrayList<>(jobs);
    }

    public static List<Job> searchJobs(String keyword) {
        List<Job> results = new ArrayList<>();

        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllJobs();
        }

        String query = keyword.trim().toLowerCase();

        for (Job job : jobs) {
            if (contains(job.getTitle(), query)
                    || contains(job.getCompany(), query)
                    || contains(job.getCity(), query)
                    || contains(job.getType(), query)
                    || contains(job.getDescription(), query)) {
                results.add(job);
            }
        }

        return results;
    }

    private static boolean contains(String value, String query) {
        return value != null &&
                value.toLowerCase().contains(query);
    }

    public static void removeJob(String title) {
        if (title == null) return;

        for (int i = jobs.size() - 1; i >= 0; i--) {
            if (title.equals(jobs.get(i).getTitle())) {
                jobs.remove(i);
            }
        }
    }

    public static void clearJobs() {
        jobs.clear();
    }

    public static int getJobCount() {
        return jobs.size();
    }
}
