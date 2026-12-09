package tj.kor.app.data;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import tj.kor.app.models.Job;

public class FirebaseJobRepository {

    private static final FirebaseFirestore db =
            FirebaseFirestore.getInstance();

    private FirebaseJobRepository() {
    }

    public interface ActionCallback {
        void onSuccess();
        void onError(Exception error);
    }

    public interface JobsCallback {
        void onSuccess(List<Job> jobs);
        void onError(Exception error);
    }

    public static void addJob(Job job, ActionCallback callback) {
        FirebaseUser user =
                FirebaseAuth.getInstance().getCurrentUser();

        if (user == null) {
            if (callback != null) {
                callback.onError(
                        new Exception("Аввал ба аккаунт ворид шавед")
                );
            }
            return;
        }

        if (job == null) {
            if (callback != null) {
                callback.onError(
                        new Exception("Маълумоти вакансия холӣ аст")
                );
            }
            return;
        }

        Map<String, Object> data = new HashMap<>();

        data.put("title", job.getTitle());
        data.put("company", job.getCompany());
        data.put("city", job.getCity());
        data.put("salary", job.getSalary());
        data.put("type", job.getType());
        data.put("description", job.getDescription());
        data.put("ownerId", user.getUid());
        data.put("status", "pending");
        data.put("createdAt", FieldValue.serverTimestamp());

        db.collection("jobs")
                .add(data)
                .addOnSuccessListener(documentReference -> {
                    if (callback != null) {
                        callback.onSuccess();
                    }
                })
                .addOnFailureListener(error -> {
                    if (callback != null) {
                        callback.onError(error);
                    }
                });
    }

    public static void getAllJobs(JobsCallback callback) {
        db.collection("jobs")
                .whereEqualTo("status", "active")
                .get()
                .addOnSuccessListener(snapshot -> {

                    List<Job> jobs = new ArrayList<>();

                    for (DocumentSnapshot document : snapshot) {

                        Job job = new Job(
                                document.getString("title"),
                                document.getString("company"),
                                document.getString("city"),
                                document.getString("salary"),
                                document.getString("type"),
                                document.getString("description")
                        );

                        // ID-и ҳақиқии ҳуҷҷати Firebase
                        job.setId(document.getId());

                        job.setOwnerId(
                                document.getString("ownerId")
                        );

                        job.setStatus(
                                document.getString("status")
                        );

                        jobs.add(job);
                    }

                    if (callback != null) {
                        callback.onSuccess(jobs);
                    }
                })
                .addOnFailureListener(error -> {
                    if (callback != null) {
                        callback.onError(error);
                    }
                });
    }
}
