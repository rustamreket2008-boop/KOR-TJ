package tj.kor.app.data;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.models.Cv;

public class CvRepository {

    private static final List<Cv> cvs = new ArrayList<>();

    private CvRepository() {
    }

    public static void addCv(Cv cv) {
        if (cv == null) return;

        if (cv.getId() != null && getCvById(cv.getId()) != null) {
            return;
        }

        cvs.add(cv);
    }

    public static List<Cv> getAllCvs() {
        return new ArrayList<>(cvs);
    }

    public static Cv getCvById(String id) {
        if (id == null) return null;

        for (Cv cv : cvs) {
            if (id.equals(cv.getId())) {
                return cv;
            }
        }

        return null;
    }

    public static Cv getCvByUserId(String userId) {
        if (userId == null) return null;

        for (Cv cv : cvs) {
            if (userId.equals(cv.getUserId())) {
                return cv;
            }
        }

        return null;
    }

    public static void updateCv(Cv updatedCv) {
        if (updatedCv == null || updatedCv.getId() == null) return;

        for (int i = 0; i < cvs.size(); i++) {
            if (updatedCv.getId().equals(cvs.get(i).getId())) {
                cvs.set(i, updatedCv);
                return;
            }
        }

        cvs.add(updatedCv);
    }

    public static void removeCv(String id) {
        if (id == null) return;

        for (int i = cvs.size() - 1; i >= 0; i--) {
            if (id.equals(cvs.get(i).getId())) {
                cvs.remove(i);
            }
        }
    }

    public static int getCvCount() {
        return cvs.size();
    }

    public static void clearCvs() {
        cvs.clear();
    }
}
