package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.widget.*;

import tj.kor.app.utils.AppColors;

public class EditProfileActivity extends Activity {

    EditText nameInput, phoneInput, emailInput;
    EditText cityInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 24, 20, 24);
        root.setBackgroundColor(AppColors.BACKGROUND);

        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("ТАҲРИРИ ПРОФИЛ");
        title.setTextColor(AppColors.BLUE);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Маълумоти худро навсозӣ кунед");
        subtitle.setTextColor(AppColors.TEXT_SECONDARY);
        subtitle.setTextSize(14);
        subtitle.setPadding(0, 6, 0, 25);
        root.addView(subtitle);

        nameInput = addField(root, "Ному насаб", "Номи худро нависед");
        phoneInput = addField(root, "Рақами телефон", "+992");
        emailInput = addField(root, "Email", "example@email.com");
        cityInput = addField(root, "Шаҳр", "Душанбе");

        TextView note = new TextView(this);
        note.setText("Маълумоти дурустро ворид намоед.");
        note.setTextColor(AppColors.TEXT_SECONDARY);
        note.setTextSize(13);
        note.setPadding(0, 10, 0, 20);
        root.addView(note);

        Button save = new Button(this);
        save.setText("САБТ КАРДАН");
        save.setTextColor(Color.WHITE);
        save.setTextSize(15);
        save.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(AppColors.BLUE)
        );

        root.addView(save,
            new LinearLayout.LayoutParams(-1, 55));

        save.setOnClickListener(v -> {
            String name = nameInput.getText().toString().trim();
            String phone = phoneInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String city = cityInput.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty()
                    || city.isEmpty()) {
                Toast.makeText(this,
                    "Ном, телефон ва шаҳрро пур кунед",
                    Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                "Маълумот қабул шуд. Пайвастшавӣ баъдтар илова мешавад.",
                Toast.LENGTH_LONG).show();

            finish();
        });

        setContentView(scroll);
    }

    private EditText addField(LinearLayout root,
                              String label, String hint) {

        TextView text = new TextView(this);
        text.setText(label);
        text.setTextColor(Color.WHITE);
        text.setTextSize(14);
        text.setPadding(0, 10, 0, 7);
        root.addView(text);

        EditText input = new EditText(this);
        input.setHint(hint);
        input.setHintTextColor(AppColors.TEXT_SECONDARY);
        input.setTextColor(Color.WHITE);
        input.setTextSize(15);
        input.setSingleLine(true);
        input.setPadding(14, 10, 14, 10);
        input.setBackgroundColor(AppColors.CARD);

        root.addView(input,
            new LinearLayout.LayoutParams(-1, 55));

        return input;
    }
}
