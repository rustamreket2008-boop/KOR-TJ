package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.*;

import tj.kor.app.utils.AppColors;

public class NotificationsActivity extends Activity {

    LinearLayout list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(18, 22, 18, 18);
        root.setBackgroundColor(AppColors.BACKGROUND);

        TextView title = new TextView(this);
        title.setText("ОГОҲИНОМАҲО");
        title.setTextColor(AppColors.BLUE);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Ҳамаи хабарҳои муҳим дар як ҷо");
        subtitle.setTextColor(AppColors.TEXT_SECONDARY);
        subtitle.setTextSize(14);
        subtitle.setPadding(0, 6, 0, 20);
        root.addView(subtitle);

        ScrollView scroll = new ScrollView(this);
        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(list);
        root.addView(scroll,
            new LinearLayout.LayoutParams(-1, 0, 1));

        addNotification("💼", "Ҷойи кори нав",
            "Барои шумо як ҷойи кори нав пешниҳод шуд.",
            "Ҳоло", AppColors.BLUE);

        addNotification("✅", "Ариза қабул шуд",
            "Аризаи шумо аз ҷониби корфармо қабул гардид.",
            "Имрӯз", AppColors.GREEN);

        addNotification("💬", "Паёми нав",
            "Шумо паёми нав гирифтед.",
            "Имрӯз", AppColors.BLUE);

        addNotification("⭐", "Баҳои нав",
            "Профили шумо метавонад баҳо гирад.",
            "Дирӯз", AppColors.ORANGE);

        addNotification("🔔", "Хуш омадед!",
            "Ташаккур барои истифодаи KOR.TJ.",
            "Дирӯз", AppColors.BLUE);

        Button clear = new Button(this);
        clear.setText("Тоза кардани рӯйхат");
        clear.setTextColor(Color.WHITE);
        clear.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(AppColors.RED)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, 52);
        params.setMargins(0, 15, 0, 0);
        root.addView(clear, params);

        clear.setOnClickListener(v -> {
            list.removeAllViews();
            Toast.makeText(this,
                "Рӯйхати намунавӣ тоза шуд",
                Toast.LENGTH_SHORT).show();
        });

        setContentView(root);
    }

    private void addNotification(String icon,
                                 String heading,
                                 String message,
                                 String time,
                                 int color) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setPadding(14, 15, 14, 15);
        card.setBackgroundColor(AppColors.CARD);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 11);

        TextView symbol = new TextView(this);
        symbol.setText(icon);
        symbol.setTextSize(25);
        symbol.setTextColor(color);
        symbol.setPadding(0, 0, 12, 0);

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);

        TextView title = new TextView(this);
        title.setText(heading);
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setTypeface(null, Typeface.BOLD);

        TextView description = new TextView(this);
        description.setText(message);
        description.setTextColor(AppColors.TEXT_SECONDARY);
        description.setTextSize(13);
        description.setPadding(0, 5, 0, 5);

        TextView date = new TextView(this);
        date.setText(time);
        date.setTextColor(color);
        date.setTextSize(11);

        content.addView(title);
        content.addView(description);
        content.addView(date);

        card.addView(symbol);
        card.addView(content,
            new LinearLayout.LayoutParams(0, -2, 1));

        list.addView(card, params);
    }
}
