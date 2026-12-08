package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;

public class LoginActivity extends Activity {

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

    EditText input(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(white);
        e.setHintTextColor(Color.GRAY);
        e.setSingleLine(true);
        e.setPadding(18, 12, 18, 12);
        e.setBackground(shape(Color.rgb(17, 31, 51)));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 10, 0, 10);
        root.addView(e, p);

        return e;
    }

    Button button(String value) {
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

        TextView logo = makeText("KOR.TJ", 36, blue);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView title = makeText(
                "Ба ҳисоби худ ворид шавед",
                21, white);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 15, 0, 25);
        root.addView(title);

        EditText phone = input("Рақами телефон");
        phone.setInputType(3);

        EditText password = input("Рамз");
        password.setInputType(129);

        Button login = button("ВОРОИД ШУДАН");

        login.setOnClickListener(v -> {
            if (phone.getText().toString().trim().isEmpty()
                    || password.getText().toString().isEmpty()) {
                Toast.makeText(this,
                        "Ҳамаи майдонҳоро пур кунед",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "Воридшавии онлайн ҳоло фаъол нест",
                        Toast.LENGTH_LONG).show();
            }
        });

        TextView register = makeText(
                "Ҳоло ҳисоб надоред? Бақайдгирӣ",
                15, blue);
        register.setGravity(Gravity.CENTER);
        register.setPadding(0, 20, 0, 10);
        root.addView(register);

        register.setOnClickListener(v -> {
            startActivity(new Intent(
                    this, RegisterActivity.class));
        });

        setContentView(root);
    }
}
