package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class JobDetailsActivity extends Activity {

    int bg = Color.rgb(5, 11, 22);
    int blue = Color.rgb(25, 135, 255);
    int white = Color.WHITE;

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

    void section(LinearLayout root, String title, String value) {
        TextView h = makeText(title, 18, blue);
        h.setTypeface(null, Typeface.BOLD);
        h.setPadding(0, 20, 0, 8);
        root.addView(h);

        TextView body = makeText(value, 15,
                Color.rgb(205, 218, 235));
        root.addView(body);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String jobTitle = getIntent().getStringExtra("job_title");
        String company = getIntent().getStringExtra("company");
        String city = getIntent().getStringExtra("city");
        String salary = getIntent().getStringExtra("salary");

        if (jobTitle == null) jobTitle = "Барномасоз";
        if (company == null) company = "IT Company";
        if (city == null) city = "Душанбе";
        if (salary == null) salary = "5000 сомонӣ";

        ScrollView scroll = new ScrollView(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 30, 22, 25);
        root.setBackgroundColor(bg);

        TextView logo = makeText("KOR.TJ", 27, blue);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView title = makeText(jobTitle, 27, white);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 25, 0, 10);
        root.addView(title);

        TextView companyText = makeText(
                "🏢 " + company, 17, Color.LTGRAY);
        root.addView(companyText);

        TextView location = makeText(
                "📍 " + city, 16, Color.LTGRAY);
        location.setPadding(0, 10, 0, 10);
        root.addView(location);

        TextView money = makeText(
                "💰 " + salary, 22, blue);
        money.setTypeface(null, Typeface.BOLD);
        money.setPadding(0, 10, 0, 15);
        root.addView(money);

        section(root, "Дар бораи вазифа",
                "Ширкат барои васеъ кардани гурӯҳи худ корманди нав меҷӯяд. "
                + "Номзад бояд масъулиятшинос, фаъол ва хоҳиши омӯзиш дошта бошад.");

        section(root, "Талабот",
                "• Маълумоти мувофиқ\n"
                + "• Масъулиятшиносӣ\n"
                + "• Қобилияти кор дар гурӯҳ\n"
                + "• Таҷрибаи корӣ бартарӣ дорад");

        section(root, "Шартҳои кор",
                "• Реҷаи корӣ: пурра\n"
                + "• Ҷойи кор: " + city + "\n"
                + "• Маош: " + salary + "\n"
                + "• Шартҳои иловагӣ ҳангоми мусоҳиба муайян мешаванд.");

        Button apply = new Button(this);
        apply.setText("ФИРИСТОДАНИ АРИЗА");
        apply.setTextColor(white);
        apply.setAllCaps(false);
        apply.setBackground(shape(blue));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 30, 0, 15);
        root.addView(apply, p);

        apply.setOnClickListener(v ->
                Toast.makeText(this,
                "Фиристодани ариза баъд аз пайваст кардани система фаъол мешавад",
                Toast.LENGTH_LONG).show());

        scroll.addView(root);
        setContentView(scroll);
    }
}
