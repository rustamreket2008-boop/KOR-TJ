package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Report;

public class ReportRepository {

    private static final List<Report> reports = new ArrayList<>();

    private ReportRepository() {
    }

    public static void addReport(Report report) {
        if (report != null) {
            reports.add(report);
        }
    }

    public static List<Report> getAllReports() {
        return new ArrayList<>(reports);
    }

    public static List<Report> getReportsByUser(String userId) {
        List<Report> result = new ArrayList<>();

        if (userId == null) return result;

        for (Report report : reports) {
            if (userId.equals(report.getUserId())) {
                result.add(report);
            }
        }

        return result;
    }

    public static void updateStatus(String reportId, String status) {
        if (reportId == null || status == null) return;

        for (Report report : reports) {
            if (reportId.equals(report.getId())) {
                report.setStatus(status);
                return;
            }
        }
    }

    public static int getReportCount() {
        return reports.size();
    }

    public static void clearReports() {
        reports.clear();
    }
}
