package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

public class MessagesActivity extends Activity {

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

    void addChat(String name, String company, String message) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 17, 18, 17);
        card.setBackground(shape(Color.rgb(17, 31, 51)));

        TextView person = makeText(
                "👤 " + name, 18, white);
        person.setTypeface(null, Typeface.BOLD);

        TextView companyText = makeText(
                company, 13, blue);

        TextView lastMessage = makeText(
                message, 14, Color.LTGRAY);
        lastMessage.setPadding(0, 8, 0, 0);

        card.addView(person);
        card.addView(companyText);
        card.addView(lastMessage);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, 13);
        list.addView(card, p);

        card.setOnClickListener(v -> {
            Intent intent = new Intent(
                    this, ChatActivity.class);
            intent.putExtra("person_name", name);
            intent.putExtra("company_name", company);
            startActivity(intent);
        });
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
                "Паёмҳо 💬", 25, white);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 22, 0, 18);
        root.addView(title);

        ScrollView scroll = new ScrollView(this);

        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(list);
        root.addView(scroll,
                new LinearLayout.LayoutParams(-1, 0, 1));

        addChat(
                "Ширкати IT",
                "Масъалаи мусоҳиба",
                "Салом! Мо аризаи шуморо дидем.");

        addChat(
                "Finance Group",
                "Вакансияи муҳосиб",
                "Лутфан вақти мусоҳибаро интихоб кунед.");

        addChat(
                "Creative Studio",
                "Вазифаи дизайнер",
                "Ташаккур барои муроҷиат.");

        setContentView(root);
    }
}
