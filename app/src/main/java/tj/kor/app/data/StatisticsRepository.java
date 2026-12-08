package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.JobStatistics;

public class StatisticsRepository {

    private static final List<JobStatistics> statistics =
            new ArrayList<>();

    private StatisticsRepository() {
    }

    public static void addStatistics(JobStatistics item) {
        if (item == null) return;

        if (item.getJobId() != null &&
                getStatistics(item.getJobId()) != null) {
            return;
        }

        statistics.add(item);
    }

    public static JobStatistics getStatistics(String jobId) {
        if (jobId == null) return null;

        for (JobStatistics item : statistics) {
            if (jobId.equals(item.getJobId())) {
                return item;
            }
        }

        return null;
    }

    public static List<JobStatistics> getAllStatistics() {
        return new ArrayList<>(statistics);
    }

    public static void removeStatistics(String jobId) {
        if (jobId == null) return;

        for (int i = statistics.size() - 1; i >= 0; i--) {
            if (jobId.equals(statistics.get(i).getJobId())) {
                statistics.remove(i);
            }
        }
    }

    public static int getTotalViews() {
        int total = 0;

        for (JobStatistics item : statistics) {
            total += item.getViews();
        }

        return total;
    }

    public static int getTotalApplications() {
        int total = 0;

        for (JobStatistics item : statistics) {
            total += item.getApplications();
        }

        return total;
    }

    public static void clearStatistics() {
        statistics.clear();
    }
}
