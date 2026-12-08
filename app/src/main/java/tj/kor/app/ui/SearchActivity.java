package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import android.text.Editable;
import android.text.TextWatcher;

public class SearchActivity extends Activity {

    int bg = Color.rgb(5, 11, 22);
    int blue = Color.rgb(25, 135, 255);
    int white = Color.WHITE;

    LinearLayout results;

    String[][] jobs = {
        {"Барномасоз", "IT Company", "Душанбе", "5000 сомонӣ"},
        {"Муҳосиб", "Finance Group", "Хуҷанд", "3500 сомонӣ"},
        {"Дизайнер", "Creative Studio", "Душанбе", "4000 сомонӣ"},
        {"Ронанда", "Logistics TJ", "Бохтар", "3000 сомонӣ"},
        {"Омӯзгор", "Education Center", "Кӯлоб", "2500 сомонӣ"},
        {"Ошпаз", "Grand Restaurant", "Душанбе", "2800 сомонӣ"},
        {"Менеҷер", "Business Group", "Ваҳдат", "4500 сомонӣ"}
    };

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

    void showJobs(String query, String city) {
        results.removeAllViews();

        int count = 0;

        for (String[] job : jobs) {
            String all = (job[0] + " " + job[1] + " "
                    + job[2]).toLowerCase();

            boolean matchesQuery = query.isEmpty()
                    || all.contains(query.toLowerCase());

            boolean matchesCity = city.equals("Ҳама")
                    || job[2].equals(city);

            if (matchesQuery && matchesCity) {
                addJob(job);
                count++;
            }
        }

        if (count == 0) {
            TextView empty = makeText(
                    "Ҷойи кор ёфт нашуд",
                    17, white);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(0, 30, 0, 30);
            results.addView(empty);
        }
    }

    void addJob(String[] job) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackground(shape(Color.rgb(17, 31, 51)));

        TextView title = makeText(job[0], 19, white);
        title.setTypeface(null, Typeface.BOLD);

        TextView company = makeText(
                job[1], 14, Color.LTGRAY);

        TextView city = makeText(
                "📍 " + job[2], 14, Color.LTGRAY);

        TextView salary = makeText(
                "💰 " + job[3], 16, blue);

        card.addView(title);
        card.addView(company);
        card.addView(city);
        card.addView(salary);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, 13);
        results.addView(card, p);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 25, 20, 15);
        root.setBackgroundColor(bg);

        TextView heading = makeText(
                "Ҷустуҷӯи ҷойи кор",
                26, white);
        heading.setTypeface(null, Typeface.BOLD);
        root.addView(heading);

        EditText search = new EditText(this);
        search.setHint("Касб ё номи ширкат...");
        search.setTextColor(white);
        search.setHintTextColor(Color.GRAY);
        search.setSingleLine(true);
        search.setPadding(15, 8, 15, 8);
        search.setBackground(shape(
                Color.rgb(17, 31, 51)));

        LinearLayout.LayoutParams sp =
                new LinearLayout.LayoutParams(-1, -2);
        sp.setMargins(0, 18, 0, 12);
        root.addView(search, sp);

        TextView cityTitle = makeText(
                "Интихоби шаҳр",
                16, white);
        root.addView(cityTitle);

        Spinner citySpinner = new Spinner(this);

        String[] cities = {
            "Ҳама", "Душанбе", "Хуҷанд",
            "Бохтар", "Кӯлоб", "Ваҳдат",
            "Истаравшан", "Турсунзода",
            "Исфара", "Панҷакент",
            "Хоруғ"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                cities);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        citySpinner.setAdapter(adapter);
        root.addView(citySpinner);

        TextView resultTitle = makeText(
                "Вакансияҳо",
                21, blue);
        resultTitle.setTypeface(null, Typeface.BOLD);
        resultTitle.setPadding(0, 20, 0, 12);
        root.addView(resultTitle);

        ScrollView scroll = new ScrollView(this);
        results = new LinearLayout(this);
        results.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(results);
        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1));

        Runnable filter = () -> showJobs(
                search.getText().toString(),
                citySpinner.getSelectedItem().toString());

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {}

            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {
                filter.run();
            }

            public void afterTextChanged(Editable e) {}
        });

        citySpinner.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {
            public void onItemSelected(
                    android.widget.AdapterView<?> parent,
                    android.view.View view,
                    int position, long id) {
                filter.run();
            }

            public void onNothingSelected(
                    android.widget.AdapterView<?> parent) {}
        });

        showJobs("", "Ҳама");
        setContentView(root);
    }
}
