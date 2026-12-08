package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

import tj.kor.app.utils.AppColors;

public class AdminActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18, 22, 18, 25);
        root.setBackgroundColor(AppColors.BACKGROUND);

        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("KOR.TJ ADMIN");
        title.setTextColor(AppColors.BLUE);
        title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Панели идоракунии платформа");
        subtitle.setTextColor(AppColors.TEXT_SECONDARY);
        subtitle.setTextSize(14);
        subtitle.setPadding(0, 5, 0, 22);
        root.addView(subtitle);

        addStat(root, "👥", "Корбарон", "1 250");
        addStat(root, "💼", "Ҷойҳои корӣ", "340");
        addStat(root, "📨", "Аризаҳо", "890");
        addStat(root, "⚠️", "Шикоятҳо", "12");

        TextView section = new TextView(this);
        section.setText("ИДОРАКУНИИ ПЛАТФОРМА");
        section.setTextColor(Color.WHITE);
        section.setTextSize(17);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(0, 25, 0, 12);
        root.addView(section);

        addAction(root, "👤  Идоракунии корбарон",
            "Дидани рӯйхат ва маълумоти корбарон");

        addAction(root, "💼  Идоракунии ҷойҳои корӣ",
            "Санҷиш ва назорати эълонҳо");

        addAction(root, "🚨  Шикоятҳо",
            "Баррасии шикоятҳои истифодабарандагон");

        addAction(root, "🏢  Ширкатҳо",
            "Санҷиши профилҳои ширкатҳо");

        addAction(root, "📊  Омори платформа",
            "Намоиши маълумоти умумӣ");

        TextView warning = new TextView(this);
        warning.setText(
            "⚠️ Ин панели намоишӣ аст. Барои дастрасии воқеии администратор ва ҳифзи маълумот бояд иҷозатҳо ва сервер илова карда шаванд."
        );
        warning.setTextColor(AppColors.ORANGE);
        warning.setTextSize(13);
        warning.setPadding(14, 18, 14, 18);
        warning.setBackgroundColor(AppColors.CARD);
        warning.setGravity(Gravity.CENTER);
        root.addView(warning);

        setContentView(scroll);
    }

    private void addStat(LinearLayout root,
                         String icon,
                         String label,
                         String value) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackgroundColor(AppColors.CARD);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 10);

        TextView symbol = new TextView(this);
        symbol.setText(icon);
        symbol.setTextSize(25);

        TextView name = new TextView(this);
        name.setText(label);
        name.setTextColor(AppColors.TEXT_SECONDARY);
        name.setTextSize(14);
        name.setPadding(0, 6, 0, 3);

        TextView number = new TextView(this);
        number.setText(value);
        number.setTextColor(AppColors.BLUE);
        number.setTextSize(25);
        number.setTypeface(null, Typeface.BOLD);

        card.addView(symbol);
        card.addView(name);
        card.addView(number);

        root.addView(card, params);
    }

    private void addAction(LinearLayout root,
                           String title,
                           String description) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 16, 16, 16);
        card.setBackgroundColor(AppColors.CARD_LIGHT);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 10);

        TextView heading = new TextView(this);
        heading.setText(title);
        heading.setTextColor(Color.WHITE);
        heading.setTextSize(16);
        heading.setTypeface(null, Typeface.BOLD);

        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextColor(AppColors.TEXT_SECONDARY);
        detail.setTextSize(13);
        detail.setPadding(0, 6, 0, 0);

        card.addView(heading);
        card.addView(detail);

        card.setOnClickListener(v ->
            Toast.makeText(this,
                "Ин бахшро баъдтар фаъол мекунем",
                Toast.LENGTH_SHORT).show()
        );

        root.addView(card, params);
    }
}
