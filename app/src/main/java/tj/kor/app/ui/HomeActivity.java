package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;

public class HomeActivity extends Activity {

    int bg = Color.rgb(7, 13, 25);
    int blue = Color.rgb(30, 136, 255);
    int white = Color.WHITE;

    LinearLayout root;
    LinearLayout content;

    TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    void section(String value) {
        TextView t = text(value, 21, white);
        t.setTypeface(null, Typeface.BOLD);
        t.setPadding(0, 25, 0, 14);
        content.addView(t);
    }

    void card(String value, String detail) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setPadding(18, 16, 18, 16);
        item.setBackgroundColor(Color.rgb(17, 31, 51));

        TextView title = text(value, 17, white);
        title.setTypeface(null, Typeface.BOLD);

        TextView desc = text(detail, 13,
                Color.rgb(165, 190, 220));
        desc.setPadding(0, 8, 0, 0);

        item.addView(title);
        item.addView(desc);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, 12);
        content.addView(item, p);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(bg);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(22, 35, 22, 25);

        TextView logo = text("KOR.TJ", 32, blue);
        logo.setTypeface(null, Typeface.BOLD);
        content.addView(logo);

        TextView slogan = text(
                "Ҷойи кори худро пайдо кун!",
                16, white);
        slogan.setPadding(0, 8, 0, 22);
        content.addView(slogan);

        card("🔍 Ҷустуҷӯи ҷойи кор",
                "Касб, шаҳр ё номи ширкатро нависед");

        section("Категорияҳои кор");

        card("💻 IT ва технология",
                "Барномасозӣ, дизайн ва компютер");
        card("🏢 Кори офисӣ",
                "Менеҷер, котиб ва муҳосиб");
        card("🏗️ Сохтмон",
                "Усто, муҳандис ва сохтмончӣ");
        card("🍽️ Ресторан ва меҳмонхона",
                "Ошпаз, пешхизмат ва мудир");
        card("🚚 Нақлиёт ва расондан",
                "Ронанда ва курьер");
        card("📚 Маориф",
                "Омӯзгор ва мураббӣ");
        card("🏥 Тиб",
                "Духтур ва корманди тиббӣ");

        section("Имкониятҳои KOR.TJ");

        card("👤 Корҷӯ",
                "Ҷойи кор ёбед ва ариза фиристед");
        card("🏬 Корфармо",
                "Эълон гузоред ва корманд пайдо кунед");

        scroll.addView(content);
        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1));

        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER);
        nav.setPadding(3, 15, 3, 15);
        nav.setBackgroundColor(Color.rgb(13, 24, 40));

        String[] menus = {
            "🏠\nАсосӣ",
            "🔎\nҶустуҷӯ",
            "❤️\nДӯстдошта",
            "💬\nПаёмҳо",
            "👤\nПрофил"
        };

        for (String menu : menus) {
            TextView button = text(menu, 11, white);
            button.setGravity(Gravity.CENTER);
            nav.addView(button,
                    new LinearLayout.LayoutParams(0, -2, 1));
        }

        root.addView(nav);
        setContentView(root);
    }
}
