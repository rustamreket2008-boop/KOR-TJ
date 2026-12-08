package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.widget.*;

import tj.kor.app.data.FavoriteRepository;
import tj.kor.app.models.Favorite;

public class JobDetailsActivity extends Activity {

    private final int bg = Color.rgb(5, 11, 22);
    private final int blue = Color.rgb(25, 135, 255);
    private final int white = Color.WHITE;

    private String jobTitle;
    private String company;
    private String city;
    private String salary;
    private String favoriteId;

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
        d.setCornerRadius(18);
        return d;
    }

    private void section(LinearLayout root, String title, String value) {
        TextView heading = makeText(title, 18, blue);
        heading.setTypeface(null, Typeface.BOLD);
        heading.setPadding(0, 20, 0, 8);
        root.addView(heading);

        TextView body = makeText(value, 15, Color.rgb(205, 218, 235));
        root.addView(body);
    }

    private void toggleFavorite(Button button) {
        if (FavoriteRepository.isFavorite(favoriteId)) {
            FavoriteRepository.removeFavorite(favoriteId);
            button.setText("❤️ Ба дӯстдоштаҳо");
            Toast.makeText(this, "Аз дӯстдоштаҳо хориҷ шуд",
                    Toast.LENGTH_SHORT).show();
        } else {
            Favorite favorite = new Favorite(
                    favoriteId,
                    "",
                    favoriteId,
                    jobTitle,
                    company,
                    city,
                    salary,
                    String.valueOf(System.currentTimeMillis())
            );

            FavoriteRepository.addFavorite(favorite);
            button.setText("💙 Дар дӯстдоштаҳо");
            Toast.makeText(this, "Ба дӯстдоштаҳо илова шуд",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        jobTitle = getIntent().getStringExtra("job_title");
        company = getIntent().getStringExtra("company");
        city = getIntent().getStringExtra("city");
        salary = getIntent().getStringExtra("salary");

        if (jobTitle == null) jobTitle = "Барномасоз";
        if (company == null) company = "IT Company";
        if (city == null) city = "Душанбе";
        if (salary == null) salary = "5000 сомонӣ";

        favoriteId = jobTitle + "_" + company + "_" + city;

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

        root.addView(makeText("🏢 " + company, 17, Color.LTGRAY));

        TextView location = makeText("📍 " + city, 16, Color.LTGRAY);
        location.setPadding(0, 10, 0, 10);
        root.addView(location);

        TextView money = makeText("💰 " + salary, 22, blue);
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

        Button favoriteButton = new Button(this);
        favoriteButton.setText(
                FavoriteRepository.isFavorite(favoriteId)
                        ? "💙 Дар дӯстдоштаҳо"
                        : "❤️ Ба дӯстдоштаҳо"
        );
        favoriteButton.setTextColor(white);
        favoriteButton.setAllCaps(false);
        favoriteButton.setBackground(shape(Color.rgb(35, 55, 85)));

        LinearLayout.LayoutParams buttonParams =
                new LinearLayout.LayoutParams(-1, -2);
        buttonParams.setMargins(0, 25, 0, 10);
        root.addView(favoriteButton, buttonParams);

        favoriteButton.setOnClickListener(v ->
                toggleFavorite(favoriteButton));

        Button apply = new Button(this);
        apply.setText("ФИРИСТОДАНИ АРИЗА");
        apply.setTextColor(white);
        apply.setAllCaps(false);
        apply.setBackground(shape(blue));

        LinearLayout.LayoutParams applyParams =
                new LinearLayout.LayoutParams(-1, -2);
        applyParams.setMargins(0, 10, 0, 15);
        root.addView(apply, applyParams);

        apply.setOnClickListener(v ->
                Toast.makeText(this,
                        "Фиристодани ариза баъд аз пайваст кардани система фаъол мешавад",
                        Toast.LENGTH_LONG).show());

        scroll.addView(root);
        setContentView(scroll);
    }
}
