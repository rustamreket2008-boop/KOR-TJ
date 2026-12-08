package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class HomeActivity extends Activity {

    private final int BG = Color.rgb(7, 13, 25);
    private final int BLUE = Color.rgb(30, 136, 255);
    private final int WHITE = Color.WHITE;
    private final int CARD = Color.rgb(17, 31, 51);

    private LinearLayout content;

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
        d.setCornerRadius(20);
        return d;
    }

    private void section(String value) {
        TextView title = makeText(value, 21, WHITE);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 25, 0, 14);
        content.addView(title);
    }

    private void card(String title, String description,
                      Class<?> target) {

        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setPadding(18, 17, 18, 17);
        item.setBackground(shape(CARD));
        item.setClickable(true);
        item.setFocusable(true);

        TextView name = makeText(title, 17, WHITE);
        name.setTypeface(null, Typeface.BOLD);

        TextView detail = makeText(
                description, 13, Color.rgb(165, 190, 220));
        detail.setPadding(0, 8, 0, 0);

        item.addView(name);
        item.addView(detail);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 12);

        content.addView(item, params);

        item.setOnClickListener(v -> {
            if (target != null) {
                open(target);
            } else {
                open(SearchActivity.class);
            }
        });
    }

    private void open(Class<?> activity) {
        startActivity(new Intent(this, activity));
    }

    private TextView navItem(String icon, String title,
                             Class<?> target) {

        TextView item = makeText(
                icon + "\n" + title, 11, WHITE);

        item.setGravity(Gravity.CENTER);
        item.setPadding(2, 8, 2, 8);
        item.setClickable(true);
        item.setFocusable(true);

        item.setOnClickListener(v -> open(target));

        return item;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);

        ScrollView scroll = new ScrollView(this);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(22, 35, 22, 25);

        TextView logo = makeText("KOR.TJ", 34, BLUE);
        logo.setTypeface(null, Typeface.BOLD);
        content.addView(logo);

        TextView slogan = makeText(
                "Ҷойи кори худро дар Тоҷикистон пайдо кун!",
                15, WHITE);
        slogan.setPadding(0, 8, 0, 22);
        content.addView(slogan);

        card(
                "🔍 Ҷустуҷӯи ҷойи кор",
                "Касб, шаҳр ё номи ширкатро нависед",
                SearchActivity.class
        );

        section("Категорияҳои кор");

        card("💻 IT ва технология",
                "Барномасозӣ, дизайн ва компютер",
                SearchActivity.class);

        card("🏢 Кори офисӣ",
                "Менеҷер, котиб ва муҳосиб",
                SearchActivity.class);

        card("🏗️ Сохтмон",
                "Усто, муҳандис ва сохтмончӣ",
                SearchActivity.class);

        card("🍽️ Ресторан ва меҳмонхона",
                "Ошпаз, пешхизмат ва мудир",
                SearchActivity.class);

        card("🚚 Нақлиёт ва расондан",
                "Ронанда ва курьер",
                SearchActivity.class);

        card("📚 Маориф",
                "Омӯзгор ва мураббӣ",
                SearchActivity.class);

        card("🏥 Тиб",
                "Духтур ва корманди тиббӣ",
                SearchActivity.class);

        section("Имкониятҳои KOR.TJ");

        card("👤 Корҷӯ",
                "Ҷойи кор ёбед ва ариза фиристед",
                LoginActivity.class);

        card("🏬 Корфармо",
                "Эълони ҷойи кор гузоред",
                AddJobActivity.class);

        section("Хизматрасониҳо");

        card("❤️ Ҷойҳои дӯстдошта",
                "Вакансияҳои нигоҳдоштаро бинед",
                FavoritesActivity.class);

        card("📨 Аризаҳои ман",
                "Ҳолати дархостҳои худро бинед",
                ApplicationsActivity.class);

        scroll.addView(content);

        root.addView(scroll,
                new LinearLayout.LayoutParams(
                        -1, 0, 1
                ));

        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setPadding(3, 8, 3, 8);
        nav.setBackgroundColor(Color.rgb(13, 24, 40));

        nav.addView(navItem(
                "🏠", "Асосӣ",
                HomeActivity.class
        ), new LinearLayout.LayoutParams(0, -2, 1));

        nav.addView(navItem(
                "🔎", "Ҷустуҷӯ",
                SearchActivity.class
        ), new LinearLayout.LayoutParams(0, -2, 1));

        nav.addView(navItem(
                "❤️", "Дӯстдошта",
                FavoritesActivity.class
        ), new LinearLayout.LayoutParams(0, -2, 1));

        nav.addView(navItem(
                "💬", "Паёмҳо",
                MessagesActivity.class
        ), new LinearLayout.LayoutParams(0, -2, 1));

        nav.addView(navItem(
                "👤", "Профил",
                ProfileActivity.class
        ), new LinearLayout.LayoutParams(0, -2, 1));

        root.addView(nav);

        setContentView(root);
    }
}
