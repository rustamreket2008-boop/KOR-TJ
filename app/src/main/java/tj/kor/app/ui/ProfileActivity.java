package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

import tj.kor.app.utils.AppColors;

public class ProfileActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 20, 20, 20);
        root.setBackgroundColor(AppColors.BACKGROUND);

        TextView title = new TextView(this);
        title.setText("ПРОФИЛИ МАН");
        title.setTextColor(AppColors.BLUE);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Маълумоти аккаунти шумо");
        subtitle.setTextColor(AppColors.TEXT_SECONDARY);
        subtitle.setTextSize(14);
        subtitle.setPadding(0, 5, 0, 25);
        root.addView(subtitle);

        LinearLayout avatar = new LinearLayout(this);
        avatar.setGravity(Gravity.CENTER);
        avatar.setPadding(0, 20, 0, 20);

        TextView icon = new TextView(this);
        icon.setText("👤");
        icon.setTextSize(55);
        avatar.addView(icon);
        root.addView(avatar);

        TextView name = new TextView(this);
        name.setText("Корбари KOR.TJ");
        name.setTextColor(Color.WHITE);
        name.setTextSize(22);
        name.setTypeface(null, Typeface.BOLD);
        name.setGravity(Gravity.CENTER);
        root.addView(name);

        TextView role = new TextView(this);
        role.setText("Корҷӯ • Аккаунти стандартӣ");
        role.setTextColor(AppColors.BLUE);
        role.setTextSize(14);
        role.setGravity(Gravity.CENTER);
        role.setPadding(0, 6, 0, 25);
        root.addView(role);

        addInfo(root, "📱  Рақами телефон", "+992 XX XXX XX XX");
        addInfo(root, "✉️  Email", "example@email.com");
        addInfo(root, "📍  Шаҳр", "Душанбе");
        addInfo(root, "💼  Навъи аккаунт", "Корҷӯ");

        Button edit = new Button(this);
        edit.setText("Таҳрири профил");
        edit.setTextColor(Color.WHITE);
        edit.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(AppColors.BLUE)
        );

        LinearLayout.LayoutParams ep =
            new LinearLayout.LayoutParams(-1, 55);
        ep.setMargins(0, 25, 0, 10);
        root.addView(edit, ep);

        edit.setOnClickListener(v ->
            startActivity(new android.content.Intent(
                this, EditProfileActivity.class
            ))
        );

        Button logout = new Button(this);
        logout.setText("Баромадан аз аккаунт");
        logout.setTextColor(Color.WHITE);
        logout.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(AppColors.RED)
        );
        root.addView(logout);

        logout.setOnClickListener(v -> {
            startActivity(new android.content.Intent(
                this, LoginActivity.class
            ));
            finish();
        });

        setContentView(root);
    }

    private void addInfo(LinearLayout root,
                         String label, String value) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 14, 16, 14);
        card.setBackgroundColor(AppColors.CARD);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 10);

        TextView heading = new TextView(this);
        heading.setText(label);
        heading.setTextColor(AppColors.TEXT_SECONDARY);
        heading.setTextSize(13);

        TextView data = new TextView(this);
        data.setText(value);
        data.setTextColor(Color.WHITE);
        data.setTextSize(16);
        data.setPadding(0, 5, 0, 0);

        card.addView(heading);
        card.addView(data);
        root.addView(card, params);
    }
}
