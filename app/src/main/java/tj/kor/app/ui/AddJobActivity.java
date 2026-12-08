package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class AddJobActivity extends Activity {

    int bg = Color.rgb(5, 11, 22);
    int blue = Color.rgb(25, 135, 255);
    int white = Color.WHITE;

    LinearLayout root;

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(16);
        return d;
    }

    TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    EditText field(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(white);
        e.setHintTextColor(Color.GRAY);
        e.setPadding(16, 12, 16, 12);
        e.setBackground(shape(Color.rgb(17, 31, 51)));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 8, 0, 8);
        root.addView(e, p);

        return e;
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
                "Илова кардани ҷойи кор",
                24, white);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 22, 0, 15);
        root.addView(title);

        EditText jobTitle = field("Номи вазифа");
        EditText company = field("Номи ширкат");
        EditText city = field("Шаҳр ё ноҳия");
        EditText salary = field("Маош (сомонӣ)");
        EditText type = field("Намуди кор: пурра / нимрӯза / фосилавӣ");

        TextView descriptionTitle = makeText(
                "Тавсифи вазифа",
                16, white);
        descriptionTitle.setPadding(0, 12, 0, 8);
        root.addView(descriptionTitle);

        EditText description = field(
                "Вазифа ва масъулиятҳоро нависед...");
        description.setMinLines(4);
        description.setGravity(Gravity.TOP);
        description.setSingleLine(false);

        TextView requirementsTitle = makeText(
                "Талабот ба корманд",
                16, white);
        requirementsTitle.setPadding(0, 12, 0, 8);
        root.addView(requirementsTitle);

        EditText requirements = field(
                "Маълумот, таҷриба ва малака...");
        requirements.setMinLines(3);
        requirements.setGravity(Gravity.TOP);
        requirements.setSingleLine(false);

        EditText phone = field(
                "Рақами тамоси корфармо");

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

            if (jobTitle.getText().toString().trim().isEmpty()
                    || company.getText().toString().trim().isEmpty()
                    || city.getText().toString().trim().isEmpty()
                    || salary.getText().toString().trim().isEmpty()
                    || description.getText().toString().trim().isEmpty()
                    || phone.getText().toString().trim().isEmpty()) {

                Toast.makeText(this,
                        "Майдонҳои заруриро пур кунед",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                    "Вакансия баъд аз пайваст кардани Firebase нашр мешавад",
                    Toast.LENGTH_LONG).show();
        });

        scroll.addView(root);
        setContentView(scroll);
    }
}
