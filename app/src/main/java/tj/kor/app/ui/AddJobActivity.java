package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

import tj.kor.app.data.JobRepository;
import tj.kor.app.models.Job;

public class AddJobActivity extends Activity {

    private final int bg = Color.rgb(5, 11, 22);
    private final int blue = Color.rgb(25, 135, 255);
    private final int white = Color.WHITE;

    private LinearLayout root;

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

        TextView descriptionTitle = makeText(
                "Тавсифи вазифа", 16, white);
        descriptionTitle.setPadding(0, 12, 0, 8);
        root.addView(descriptionTitle);

        EditText description = field(
                "Вазифа ва масъулиятҳоро нависед...", 4);

        TextView requirementsTitle = makeText(
                "Талабот ба корманд", 16, white);
        requirementsTitle.setPadding(0, 12, 0, 8);
        root.addView(requirementsTitle);

        EditText requirements = field(
                "Маълумот, таҷриба ва малака...", 3);

        EditText phone = field(
                "Рақами тамоси корфармо", 1);

        Button publish = new Button(this);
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

                Toast.makeText(this,
                        "Майдонҳои заруриро пур кунед",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String fullDescription =
                    value(description)
                    + "\n\nТалабот:\n" + value(requirements)
                    + "\n\nТелефон: " + value(phone);

            Job job = new Job(
                    value(jobTitle),
                    value(company),
                    value(city),
                    value(salary) + " сомонӣ",
                    value(type),
                    fullDescription
            );

            JobRepository.addJob(job);

            Toast.makeText(this,
                    "Вакансия илова шуд!",
                    Toast.LENGTH_LONG).show();

            finish();
        });

        scroll.addView(root);
        setContentView(scroll);
    }
}
