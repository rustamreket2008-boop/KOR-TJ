package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class FavoritesActivity extends Activity {

    int bg = Color.rgb(5, 11, 22);
    int blue = Color.rgb(25, 135, 255);
    int white = Color.WHITE;

    LinearLayout list;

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

    void addFavorite(String title, String company,
                     String city, String salary) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackground(shape(Color.rgb(17, 31, 51)));

        TextView name = makeText(title, 19, white);
        name.setTypeface(null, Typeface.BOLD);

        TextView companyText = makeText(
                "🏢 " + company, 14, Color.LTGRAY);

        TextView cityText = makeText(
                "📍 " + city, 14, Color.LTGRAY);

        TextView money = makeText(
                "💰 " + salary, 16, blue);

        Button remove = new Button(this);
        remove.setText("Аз дӯстдоштаҳо хориҷ кардан");
        remove.setTextColor(white);
        remove.setAllCaps(false);
        remove.setBackground(shape(Color.rgb(180, 45, 60)));

        card.addView(name);
        card.addView(companyText);
        card.addView(cityText);
        card.addView(money);
        card.addView(remove);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, 14);
        list.addView(card, p);

        remove.setOnClickListener(v -> {
            list.removeView(card);
            Toast.makeText(this,
                    "Аз рӯйхат хориҷ шуд",
                    Toast.LENGTH_SHORT).show();

            if (list.getChildCount() == 0) {
                showEmpty();
            }
        });
    }

    void showEmpty() {
        list.removeAllViews();

        TextView empty = makeText(
                "❤️\n\nҲоло ҷойи кори дӯстдошта надоред.\n"
                + "Вакансияҳои писандидаатонро баъдтар дар ин ҷо мебинед.",
                17, Color.LTGRAY);

        empty.setGravity(Gravity.CENTER);
        empty.setPadding(15, 60, 15, 60);
        list.addView(empty);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 30, 22, 20);
        root.setBackgroundColor(bg);

        TextView logo = makeText("KOR.TJ", 27, blue);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView title = makeText(
                "❤️ Дӯстдоштаҳо",
                25, white);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 22, 0, 18);
        root.addView(title);

        ScrollView scroll = new ScrollView(this);

        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(list);
        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1));

        showEmpty();

        setContentView(root);
    }
}
