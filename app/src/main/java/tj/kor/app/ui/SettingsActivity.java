package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

import tj.kor.app.utils.AppColors;

public class SettingsActivity extends Activity {

    LinearLayout root;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 22, 20, 25);
        root.setBackgroundColor(AppColors.BACKGROUND);

        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("ТАНЗИМОТ");
        title.setTextColor(AppColors.BLUE);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Идоракунии барномаи KOR.TJ");
        subtitle.setTextColor(AppColors.TEXT_SECONDARY);
        subtitle.setTextSize(14);
        subtitle.setPadding(0, 6, 0, 22);
        root.addView(subtitle);

        addSection("ҲИСОБИ КОРБАР");
        addSetting("👤", "Профили ман",
            "Маълумоти шахсии худро бинед",
            () -> open(ProfileActivity.class));

        addSetting("🔐", "Амният",
            "Танзимоти муҳофизати аккаунт",
            () -> showInfo("Амният баъдтар фаъол мешавад"));

        addSection("ТАНЗИМОТИ БАРНОМА");
        addSetting("🔔", "Огоҳиномаҳо",
            "Идоракунии огоҳиномаҳо",
            () -> open(NotificationsActivity.class));

        addSetting("🌐", "Забон",
            "Тоҷикӣ",
            () -> showInfo("Забонҳои дигар баъдтар илова мешаванд"));

        addSetting("🎨", "Намуди барнома",
            "BLACK + BLUE",
            () -> showInfo("Мавзӯи барнома баъдтар танзим мешавад"));

        addSection("ДАР БОРАИ KOR.TJ");
        addSetting("ℹ️", "Дар бораи барнома",
            "Версияи 1.0",
            () -> showInfo("KOR.TJ — платформаи ҷустуҷӯи кор"));

        addSetting("📞", "Тамос бо мо",
            "Савол ё пешниҳод доред?",
            () -> showInfo("Маълумоти тамос баъдтар илова мешавад"));

        addSetting("📜", "Қоидаҳо ва махфият",
            "Шартҳои истифодаи платформа",
            () -> showInfo("Қоидаҳо баъдтар илова мешаванд"));

        Button logout = new Button(this);
        logout.setText("БАРОМАДАН");
        logout.setTextColor(Color.WHITE);
        logout.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(AppColors.RED)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, 55);
        params.setMargins(0, 25, 0, 0);
        root.addView(logout, params);

        logout.setOnClickListener(v ->
            open(LoginActivity.class)
        );

        setContentView(scroll);
    }

    private void addSection(String text) {
        TextView section = new TextView(this);
        section.setText(text);
        section.setTextColor(AppColors.BLUE);
        section.setTextSize(14);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(0, 20, 0, 10);
        root.addView(section);
    }

    private void addSetting(String icon,
                            String title,
                            String description,
                            Runnable action) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(15, 15, 15, 15);
        card.setBackgroundColor(AppColors.CARD);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 9);

        TextView symbol = new TextView(this);
        symbol.setText(icon);
        symbol.setTextSize(23);
        symbol.setPadding(0, 0, 14, 0);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);

        TextView heading = new TextView(this);
        heading.setText(title);
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(15);
        heading.setTypeface(null, Typeface.BOLD);

        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextColor(AppColors.TEXT_SECONDARY);
        detail.setTextSize(12);
        detail.setPadding(0, 4, 0, 0);

        content.addView(heading);
        content.addView(detail);

        TextView arrow = new TextView(this);
        arrow.setText("›");
        arrow.setTextColor(AppColors.BLUE);
        arrow.setTextSize(27);

        card.addView(symbol);
        card.addView(content,
            new LinearLayout.LayoutParams(0, -2, 1));
        card.addView(arrow);

        card.setOnClickListener(v -> action.run());

        root.addView(card, params);
    }

    private void open(Class<?> activity) {
        startActivity(new android.content.Intent(this, activity));
    }

    private void showInfo(String message) {
        Toast.makeText(this, message,
            Toast.LENGTH_SHORT).show();
    }
}
