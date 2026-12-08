package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import tj.kor.app.data.FirebaseJobRepository;
import tj.kor.app.models.Job;

public class AddJobActivity extends Activity {

    private final int bg = Color.rgb(5, 11, 22);
    private final int blue = Color.rgb(25, 135, 255);
    private final int white = Color.WHITE;

    private LinearLayout root;
    private Button publish;

    private GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(16);
        return d;
    }

    private TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    private EditText field(String hint, int minLines) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(white);
        e.setHintTextColor(Color.GRAY);
        e.setPadding(16, 12, 16, 12);
        e.setMinLines(minLines);
        e.setGravity(Gravity.TOP);
        e.setBackground(shape(Color.rgb(17, 31, 51)));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 8, 0, 8);
        root.addView(e, p);

        return e;
    }

    private String value(EditText field) {
        return field.getText().toString().trim();
    }

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 30, 22, 25);
        root.setBackgroundColor(bg);

        TextView logo = makeText("KOR.TJ", 28, blue);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView title = makeText(
                "Илова кардани ҷойи кор", 24, white);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 22, 0, 15);
        root.addView(title);

        EditText jobTitle = field("Номи вазифа", 1);
        EditText company = field("Номи ширкат", 1);
        EditText city = field("Шаҳр ё ноҳия", 1);
        EditText salary = field("Маош (сомонӣ)", 1);
        EditText type = field(
                "Намуди кор: пурра / нимрӯза / фосилавӣ", 1);

        TextView descriptionTitle =
                makeText("Тавсифи вазифа", 16, white);
        descriptionTitle.setPadding(0, 12, 0, 8);
        root.addView(descriptionTitle);

        EditText description =
                field("Вазифа ва масъулиятҳоро нависед...", 4);

        TextView requirementsTitle =
                makeText("Талабот ба корманд", 16, white);
        requirementsTitle.setPadding(0, 12, 0, 8);
        root.addView(requirementsTitle);

        EditText requirements =
                field("Маълумот, таҷриба ва малака...", 3);

        EditText phone =
                field("Рақами тамоси корфармо", 1);

        publish = new Button(this);
        publish.setText("ИНТИШОР КАРДАНИ ВАКАНСИЯ");
        publish.setTextColor(white);
        publish.setAllCaps(false);
        publish.setBackground(shape(blue));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 22, 0, 12);
        root.addView(publish, p);

        publish.setOnClickListener(v -> {

            if (value(jobTitle).isEmpty()
                    || value(company).isEmpty()
                    || value(city).isEmpty()
                    || value(salary).isEmpty()
                    || value(description).isEmpty()
                    || value(phone).isEmpty()) {
                showMessage("Майдонҳои заруриро пур кунед");
                return;
            }

            if (FirebaseAuth.getInstance().getCurrentUser() == null) {
                showMessage("Аввал ба аккаунт ворид шавед");
                return;
            }

            publish.setEnabled(false);
            publish.setText("САНҶИШИ АККАУНТ...");

            String uid = FirebaseAuth.getInstance()
                    .getCurrentUser().getUid();

            FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(uid)
                    .get()
                    .addOnSuccessListener(userDocument -> {

                        if (!userDocument.exists()
                                || !"Корфармо".equals(
                                userDocument.getString("role"))) {
                            publish.setEnabled(true);
                            publish.setText(
                                    "ИНТИШОР КАРДАНИ ВАКАНСИЯ");
                            showMessage(
                                    "Танҳо аккаунти корфармо вакансия илова карда метавонад"
                            );
                            return;
                        }

                        String fullDescription =
                                value(description)
                                + "\n\nТалабот:\n"
                                + value(requirements)
                                + "\n\nТелефон: "
                                + value(phone);

                        Job job = new Job(
                                value(jobTitle),
                                value(company),
                                value(city),
                                value(salary) + " сомонӣ",
                                value(type),
                                fullDescription
                        );

                        publish.setText("ИНТИШОР КАРДА ШУДА ИСТОДААСТ...");

                        FirebaseJobRepository.addJob(
                                job,
                                new FirebaseJobRepository.ActionCallback() {
                                    @Override
                                    public void onSuccess() {
                                        showMessage(
                                                "Вакансия ба Firebase илова шуд!"
                                        );
                                        finish();
                                    }

                                    @Override
                                    public void onError(Exception error) {
                                        publish.setEnabled(true);
                                        publish.setText(
                                                "ИНТИШОР КАРДАНИ ВАКАНСИЯ");
                                        showMessage(
                                                "Хатогӣ: " + error.getMessage()
                                        );
                                    }
                                }
                        );
                    })
                    .addOnFailureListener(error -> {
                        publish.setEnabled(true);
                        publish.setText(
                                "ИНТИШОР КАРДАНИ ВАКАНСИЯ");
                        showMessage(
                                "Хатогӣ ҳангоми санҷиши аккаунт: "
                                        + error.getMessage()
                        );
                    });
        });

        scroll.addView(root);
        setContentView(scroll);
    }
}
