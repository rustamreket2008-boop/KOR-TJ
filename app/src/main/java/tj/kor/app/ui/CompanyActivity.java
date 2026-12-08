package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

import tj.kor.app.utils.AppColors;

public class CompanyActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(20, 22, 20, 25);
        root.setBackgroundColor(AppColors.BACKGROUND);

        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("ПРОФИЛИ ШИРКАТ");
        title.setTextColor(AppColors.BLUE);
        title.setTextSize(24);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        TextView logo = new TextView(this);
        logo.setText("🏢");
        logo.setTextSize(60);
        logo.setGravity(Gravity.CENTER);
        logo.setPadding(0, 25, 0, 15);
        root.addView(logo);

        TextView company = new TextView(this);
        company.setText("KOR.TJ COMPANY");
        company.setTextColor(Color.WHITE);
        company.setTextSize(23);
        company.setTypeface(null, Typeface.BOLD);
        company.setGravity(Gravity.CENTER);
        root.addView(company);

        TextView verified = new TextView(this);
        verified.setText("✓ Профили намунавии ширкат");
        verified.setTextColor(AppColors.GREEN);
        verified.setTextSize(14);
        verified.setGravity(Gravity.CENTER);
        verified.setPadding(0, 8, 0, 25);
        root.addView(verified);

        addInfo(root, "Соҳа", "Технология ва хизматрасонӣ");
        addInfo(root, "Шаҳр", "Душанбе");
        addInfo(root, "Сомона", "www.kor.tj");
        addInfo(root, "Тавсиф", "Платформа барои пайваст кардани корҷӯён ва корфармоён дар Тоҷикистон.");

        TextView jobsTitle = new TextView(this);
        jobsTitle.setText("Ҷойҳои кории ширкат");
        jobsTitle.setTextColor(Color.WHITE);
        jobsTitle.setTextSize(19);
        jobsTitle.setTypeface(null, Typeface.BOLD);
        jobsTitle.setPadding(0, 25, 0, 12);
        root.addView(jobsTitle);

        addJob(root, "Android Developer", "Душанбе • 5000 сомонӣ");
        addJob(root, "Web Designer", "Душанбе • 4000 сомонӣ");
        addJob(root, "Менеҷер", "Душанбе • 3500 сомонӣ");

        Button edit = new Button(this);
        edit.setText("Таҳрири маълумоти ширкат");
        edit.setTextColor(Color.WHITE);
        edit.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(AppColors.BLUE)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, 55);
        params.setMargins(0, 25, 0, 0);
        root.addView(edit, params);

        edit.setOnClickListener(v ->
            Toast.makeText(this,
                "Таҳрири ширкат баъдтар илова мешавад",
                Toast.LENGTH_SHORT).show()
        );

        setContentView(scroll);
    }

    private void addInfo(LinearLayout root,
                         String label, String value) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 14, 16, 14);
        card.setBackgroundColor(AppColors.CARD);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 10);

        TextView heading = new TextView(this);
        heading.setText(label);
        heading.setTextColor(AppColors.TEXT_SECONDARY);
        heading.setTextSize(13);

        TextView content = new TextView(this);
        content.setText(value);
        content.setTextColor(Color.WHITE);
        content.setTextSize(16);
        content.setPadding(0, 5, 0, 0);

        card.addView(heading);
        card.addView(content);
        root.addView(card, params);
    }

    private void addJob(LinearLayout root,
                       String name, String details) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(16, 15, 16, 15);
        card.setBackgroundColor(AppColors.CARD_LIGHT);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(-1, -2);
        params.setMargins(0, 0, 0, 10);

        TextView jobName = new TextView(this);
        jobName.setText(name);
        jobName.setTextColor(Color.WHITE);
        jobName.setTextSize(16);
        jobName.setTypeface(null, Typeface.BOLD);

        TextView jobDetails = new TextView(this);
        jobDetails.setText(details);
        jobDetails.setTextColor(AppColors.TEXT_SECONDARY);
        jobDetails.setTextSize(13);
        jobDetails.setPadding(0, 6, 0, 0);

        card.addView(jobName);
        card.addView(jobDetails);
        root.addView(card, params);
    }
}
