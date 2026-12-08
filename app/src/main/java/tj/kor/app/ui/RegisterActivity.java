package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class RegisterActivity extends Activity {

    private final int BG = Color.rgb(5, 11, 22);
    private final int BLUE = Color.rgb(25, 135, 255);
    private final int WHITE = Color.WHITE;

    private LinearLayout root;

    private TextView makeText(String value, int size, int color) {
        TextView text = new TextView(this);
        text.setText(value);
        text.setTextSize(size);
        text.setTextColor(color);
        return text;
    }

    private GradientDrawable makeBackground(int color) {
        GradientDrawable shape = new GradientDrawable();
        shape.setColor(color);
        shape.setCornerRadius(18);
        return shape;
    }

    private EditText makeInput(String hint, int inputType) {
        EditText edit = new EditText(this);
        edit.setHint(hint);
        edit.setTextColor(WHITE);
        edit.setHintTextColor(Color.GRAY);
        edit.setInputType(inputType);
        edit.setSingleLine(true);
        edit.setPadding(18, 12, 18, 12);
        edit.setBackground(
                makeBackground(Color.rgb(17, 31, 51))
        );

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, -2
                );
        params.setMargins(0, 8, 0, 8);

        root.addView(edit, params);
        return edit;
    }

    private void showMessage(String message) {
        Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
        ).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(25, 35, 25, 35);
        root.setBackgroundColor(BG);

        TextView logo = makeText("KOR.TJ", 36, BLUE);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView title = makeText(
                "Эҷоди ҳисоби нав",
                24,
                WHITE
        );
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 15, 0, 20);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        EditText name = makeInput(
                "Ному насаб",
                1
        );

        EditText phone = makeInput(
                "Рақами телефон",
                3
        );

        EditText email = makeInput(
                "Email (ихтиёрӣ)",
                33
        );

        EditText city = makeInput(
                "Шаҳр ё ноҳия",
                1
        );

        TextView roleTitle = makeText(
                "Шумо кистед?",
                17,
                WHITE
        );
        roleTitle.setPadding(0, 15, 0, 8);
        root.addView(roleTitle);

        RadioGroup roles = new RadioGroup(this);
        roles.setOrientation(RadioGroup.VERTICAL);

        RadioButton worker = new RadioButton(this);
        worker.setText("Корҷӯ");
        worker.setTextColor(WHITE);
        worker.setChecked(true);

        RadioButton employer = new RadioButton(this);
        employer.setText("Корфармо");
        employer.setTextColor(WHITE);

        roles.addView(worker);
        roles.addView(employer);
        root.addView(roles);

        EditText password = makeInput(
                "Рамз созед",
                129
        );

        EditText confirm = makeInput(
                "Рамзро такрор кунед",
                129
        );

        Button register = new Button(this);
        register.setText("БАҚАЙДГИРӢ");
        register.setTextColor(WHITE);
        register.setTextSize(16);
        register.setTypeface(null, Typeface.BOLD);
        register.setAllCaps(false);
        register.setBackground(makeBackground(BLUE));

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(
                        -1, -2
                );
        buttonParams.setMargins(0, 20, 0, 10);
        root.addView(register, buttonParams);

        register.setOnClickListener(v -> {

            String userName =
                    name.getText().toString().trim();

            String userPhone =
                    phone.getText().toString().trim();

            String userCity =
                    city.getText().toString().trim();

            String userPassword =
                    password.getText().toString();

            String confirmPassword =
                    confirm.getText().toString();

            if (userName.isEmpty()
                    || userPhone.isEmpty()
                    || userCity.isEmpty()
                    || userPassword.isEmpty()
                    || confirmPassword.isEmpty()) {

                showMessage(
                        "Майдонҳои заруриро пур кунед"
                );
                return;
            }

            if (userPhone.length() < 9) {
                showMessage(
                        "Рақами телефон нодуруст аст"
                );
                return;
            }

            if (userPassword.length() < 6) {
                showMessage(
                        "Рамз бояд камаш 6 аломат дошта бошад"
                );
                return;
            }

            if (!userPassword.equals(confirmPassword)) {
                showMessage(
                        "Рамзҳо мувофиқат намекунанд"
                );
                return;
            }

            String role = worker.isChecked()
                    ? "Корҷӯ"
                    : "Корфармо";

            showMessage(
                    "Маълумот қабул шуд. " +
                    "Бақайдгирии онлайн баъд аз пайваст кардани Firebase фаъол мешавад."
            );
        });

        TextView back = makeText(
                "Аллакай ҳисоб доред? Воридшавӣ",
                15,
                BLUE
        );
        back.setGravity(Gravity.CENTER);
        back.setPadding(0, 20, 0, 10);
        root.addView(back);

        back.setOnClickListener(v -> finish());

        scroll.addView(root);
        setContentView(scroll);
    }
}
