package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class ApplicationsActivity extends Activity {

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

    void addApplication(String job, String company,
                        String date, String status) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackground(shape(Color.rgb(17, 31, 51)));

        TextView title = makeText(job, 19, white);
        title.setTypeface(null, Typeface.BOLD);

        TextView companyText = makeText(
                "🏢 " + company, 14, Color.LTGRAY);

        TextView dateText = makeText(
                "📅 " + date, 14, Color.LTGRAY);

        TextView statusText = makeText(
                "Ҳолат: " + status,
                15, blue);
        statusText.setTypeface(null, Typeface.BOLD);
        statusText.setPadding(0, 12, 0, 0);

        card.addView(title);
        card.addView(companyText);
        card.addView(dateText);
        card.addView(statusText);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, 14);

        list.addView(card, p);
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
                "Аризаҳои ман",
                25, white);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 22, 0, 8);
        root.addView(title);

        TextView subtitle = makeText(
                "Ҳолати аризаҳои фиристодаатонро пайгирӣ кунед.",
                14, Color.LTGRAY);
        subtitle.setPadding(0, 0, 0, 18);
        root.addView(subtitle);

        ScrollView scroll = new ScrollView(this);

        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(list);
        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1));

        addApplication(
                "Барномасоз",
                "IT Company",
                "08.12.2026",
                "Интизорӣ");

        addApplication(
                "Муҳосиб",
                "Finance Group",
                "07.12.2026",
                "Қабул шуд");

        addApplication(
                "Дизайнер",
                "Creative Studio",
                "06.12.2026",
                "Рад шуд");

        setContentView(root);
    }
}
