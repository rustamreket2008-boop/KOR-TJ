package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class RegisterActivity extends Activity {

    int bg = Color.rgb(5, 11, 22);
    int blue = Color.rgb(25, 135, 255);
    int white = Color.WHITE;

    LinearLayout root;

    TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(18);
        return d;
    }

    EditText input(String hint, int type) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(white);
        e.setHintTextColor(Color.GRAY);
        e.setInputType(type);
        e.setSingleLine(true);
        e.setPadding(18, 12, 18, 12);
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
        root.setPadding(25, 35, 25, 35);
        root.setBackgroundColor(bg);

        TextView logo = makeText("KOR.TJ", 34, blue);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView title = makeText(
                "Эҷоди ҳисоби нав",
                23, white);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 15, 0, 20);
        root.addView(title);

        EditText name = input("Ному насаб",
                0x00000001);

        EditText phone = input("Рақами телефон",
                3);

        EditText email = input("Email (ихтиёрӣ)",
                33);

        EditText city = input("Шаҳр ё ноҳия",
                0x00000001);

        TextView roleTitle = makeText(
                "Шумо кистед?",
                17, white);
        roleTitle.setPadding(0, 15, 0, 8);
        root.addView(roleTitle);

        RadioGroup roles = new RadioGroup(this);
        roles.setOrientation(RadioGroup.VERTICAL);

        RadioButton worker = new RadioButton(this);
        worker.setText("Корҷӯ");
        worker.setTextColor(white);
        worker.setChecked(true);

        RadioButton employer = new RadioButton(this);
        employer.setText("Корфармо");
        employer.setTextColor(white);

        roles.addView(worker);
        roles.addView(employer);
        root.addView(roles);

        EditText password = input("Рамз созед", 129);
        EditText confirm = input("Рамзро такрор кунед", 129);

        Button register = new Button(this);
        register.setText("БАҚАЙДГИРӢ");
        register.setTextColor(white);
        register.setAllCaps(false);
        register.setBackground(shape(blue));

        LinearLayout.LayoutParams bp =
                new LinearLayout.LayoutParams(-1, -2);
        bp.setMargins(0, 20, 0, 10);
        root.addView(register, bp);

        register.setOnClickListener(v -> {

            if (name.getText().toString().trim().isEmpty()
                    || phone.getText().toString().trim().isEmpty()
                    || city.getText().toString().trim().isEmpty()
                    || password.getText().toString().isEmpty()
                    || confirm.getText().toString().isEmpty()) {

                Toast.makeText(this,
                        "Майдонҳои заруриро пур кунед",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (!password.getText().toString().equals(
                    confirm.getText().toString())) {
                Toast.makeText(this,
                        "Рамзҳо мувофиқат намекунанд",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                    "Бақайдгирии онлайн баъд аз Firebase фаъол мешавад",
                    Toast.LENGTH_LONG).show();
        });

        TextView back = makeText(
                "Аллакай ҳисоб доред? Воридшавӣ",
                15, blue);
        back.setGravity(Gravity.CENTER);
        back.setPadding(0, 20, 0, 10);
        root.addView(back);

        back.setOnClickListener(v -> finish());

        scroll.addView(root);
        setContentView(scroll);
    }
}
