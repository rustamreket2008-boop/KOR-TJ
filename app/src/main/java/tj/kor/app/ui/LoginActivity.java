package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class LoginActivity extends Activity {

    private final int bg = Color.rgb(5, 11, 22);
    private final int blue = Color.rgb(25, 135, 255);
    private final int white = Color.WHITE;

    private LinearLayout root;

    private TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    private GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(18);
        return d;
    }

    private EditText input(String hint, int type) {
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
        p.setMargins(0, 10, 0, 10);
        root.addView(e, p);

        return e;
    }

    private Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(white);
        b.setAllCaps(false);
        b.setBackground(shape(blue));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 18, 0, 8);
        root.addView(b, p);

        return b;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(25, 30, 25, 30);
        root.setBackgroundColor(bg);

        TextView logo = makeText("KOR.TJ", 38, blue);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView subtitle = makeText(
                "Платформаи ҷустуҷӯи кор дар Тоҷикистон",
                14, Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        root.addView(subtitle);

        TextView title = makeText(
                "Ба ҳисоби худ ворид шавед",
                22, white);
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 10, 0, 20);
        root.addView(title);

        EditText phone = input("Рақами телефон", 3);
        EditText password = input("Рамз", 129);

        Button login = button("ВОРОИД ШУДАН");

        login.setOnClickListener(v -> {

            String phoneValue =
                    phone.getText().toString().trim();

            String passwordValue =
                    password.getText().toString();

            if (phoneValue.isEmpty()
                    || passwordValue.isEmpty()) {

                Toast.makeText(this,
                        "Рақами телефон ва рамзро ворид кунед",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (phoneValue.length() < 9) {
                Toast.makeText(this,
                        "Рақами телефон нодуруст аст",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (passwordValue.length() < 6) {
                Toast.makeText(this,
                        "Рамз бояд камаш 6 аломат дошта бошад",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                    "Барои воридшавӣ Firebase бояд пайваст шавад",
                    Toast.LENGTH_LONG).show();
        });

        TextView register = makeText(
                "Ҳоло ҳисоб надоред? Бақайдгирӣ",
                15, blue);
        register.setGravity(Gravity.CENTER);
        register.setPadding(0, 22, 0, 10);
        root.addView(register);

        register.setOnClickListener(v ->
                startActivity(new Intent(
                        this, RegisterActivity.class)));

        setContentView(root);
    }
}
