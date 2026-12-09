package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.text.Editable;
import android.text.TextWatcher;

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.data.FirebaseJobRepository;
import tj.kor.app.models.Job;

public class SearchActivity extends Activity {

    private final int bg = Color.rgb(5, 11, 22);
    private final int blue = Color.rgb(25, 135, 255);
    private final int white = Color.WHITE;

    private LinearLayout results;
    private TextView loading;
    private EditText search;
    private Spinner citySpinner;

    private final List<Job> allJobs = new ArrayList<>();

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

    private void loadJobs() {
        loading.setVisibility(View.VISIBLE);
        loading.setText("Вакансияҳо бор шуда истодаанд...");

        FirebaseJobRepository.getAllJobs(
                new FirebaseJobRepository.JobsCallback() {

            @Override
            public void onSuccess(List<Job> jobs) {
                allJobs.clear();

                if (jobs != null) {
                    allJobs.addAll(jobs);
                }

                loading.setVisibility(View.GONE);
                filterJobs();
            }

            @Override
            public void onError(Exception error) {
                loading.setVisibility(View.VISIBLE);
                loading.setText(
                        "Хатогӣ ҳангоми гирифтани вакансияҳо.\n"
                        + error.getMessage()
                );
            }
        });
    }

    private void filterJobs() {
        if (search == null || citySpinner == null || results == null) {
            return;
        }

        results.removeAllViews();

        String query = search.getText()
                .toString()
                .trim()
                .toLowerCase();

        String selectedCity =
                citySpinner.getSelectedItem() == null
                        ? "Ҳама"
                        : citySpinner.getSelectedItem().toString();

        int count = 0;

        for (Job job : allJobs) {

            if (job == null) {
                continue;
            }

            String title = safe(job.getTitle());
            String company = safe(job.getCompany());
            String city = safe(job.getCity());

            String all = (title + " " + company + " " + city)
                    .toLowerCase();

            boolean matchesQuery =
                    query.isEmpty() || all.contains(query);

            boolean matchesCity =
                    selectedCity.equals("Ҳама")
                    || city.equalsIgnoreCase(selectedCity);

            if (matchesQuery && matchesCity) {
                addJob(job);
                count++;
            }
        }

        if (count == 0) {
            TextView empty = makeText(
                    "Вакансия ёфт нашуд",
                    17,
                    white
            );

            empty.setGravity(Gravity.CENTER);
            empty.setPadding(0, 35, 0, 35);
            results.addView(empty);
        }
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private void addJob(Job job) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 17, 18, 17);
        card.setBackground(shape(Color.rgb(17, 31, 51)));
        card.setClickable(true);
        card.setFocusable(true);

        TextView title = makeText(
                safe(job.getTitle()), 20, white
        );
        title.setTypeface(null, Typeface.BOLD);

        TextView company = makeText(
                "🏢 " + safe(job.getCompany()),
                14, Color.LTGRAY
        );

        TextView city = makeText(
                "📍 " + safe(job.getCity()),
                14, Color.LTGRAY
        );

        TextView salary = makeText(
                "💰 " + safe(job.getSalary()),
                17, blue
        );
        salary.setTypeface(null, Typeface.BOLD);

        TextView open = makeText(
                "Дидани маълумот  →", 14, blue
        );
        open.setPadding(0, 12, 0, 0);

        card.addView(title);
        card.addView(company);
        card.addView(city);
        card.addView(salary);
        card.addView(open);

        card.setOnClickListener(v -> {

            Intent intent = new Intent(
                    SearchActivity.this,
                    JobDetailsActivity.class
            );

            intent.putExtra("job_id", safe(job.getId()));
            intent.putExtra("job_title", safe(job.getTitle()));
            intent.putExtra("company", safe(job.getCompany()));
            intent.putExtra("city", safe(job.getCity()));
            intent.putExtra("salary", safe(job.getSalary()));
            intent.putExtra("type", safe(job.getType()));
            intent.putExtra("description", safe(job.getDescription()));

            startActivity(intent);
        });

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);

        p.setMargins(0, 0, 0, 14);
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
                "Ҷустуҷӯи ҷойи кор", 26, white
        );
        heading.setTypeface(null, Typeface.BOLD);
        root.addView(heading);

        search = new EditText(this);
        search.setHint("Касб ё номи ширкат...");
        search.setTextColor(white);
        search.setHintTextColor(Color.GRAY);
        search.setSingleLine(true);
        search.setPadding(15, 8, 15, 8);
        search.setBackground(shape(Color.rgb(17, 31, 51)));

        LinearLayout.LayoutParams sp =
                new LinearLayout.LayoutParams(-1, -2);

        sp.setMargins(0, 18, 0, 12);
        root.addView(search, sp);

        TextView cityTitle = makeText(
                "Интихоби шаҳр", 16, white
        );
        root.addView(cityTitle);

        citySpinner = new Spinner(this);

        String[] cities = {
                "Ҳама", "Душанбе", "Хуҷанд",
                "Бохтар", "Кӯлоб", "Ваҳдат",
                "Истаравшан", "Турсунзода",
                "Исфара", "Панҷакент", "Хоруғ"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        cities
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        citySpinner.setAdapter(adapter);
        root.addView(citySpinner);

        TextView resultTitle = makeText(
                "Вакансияҳо", 21, blue
        );
        resultTitle.setTypeface(null, Typeface.BOLD);
        resultTitle.setPadding(0, 20, 0, 12);
        root.addView(resultTitle);

        loading = makeText(
                "Вакансияҳо бор шуда истодаанд...",
                15, Color.LTGRAY
        );
        root.addView(loading);

        ScrollView scroll = new ScrollView(this);

        results = new LinearLayout(this);
        results.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(results);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(-1, 0, 1)
        );

        search.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start,
                    int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start,
                    int before, int count) {
                filterJobs();
            }

            @Override
            public void afterTextChanged(Editable e) {
            }
        });

        citySpinner.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

            @Override
            public void onItemSelected(
                    AdapterView<?> parent,
                    View view,
                    int position,
                    long id) {
                filterJobs();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        setContentView(root);

        loadJobs();
    }
}
