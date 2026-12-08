package tj.kor.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private final int BACKGROUND = Color.rgb(7, 13, 25);
    private final int BLUE = Color.rgb(30, 136, 255);
    private final int WHITE = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 35, 24, 24);
        root.setBackgroundColor(BACKGROUND);

        TextView logo = new TextView(this);
        logo.setText("KOR.TJ");
        logo.setTextSize(32);
        logo.setTextColor(BLUE);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView slogan = new TextView(this);
        slogan.setText("Ҷойи кори худро пайдо кун!");
        slogan.setTextSize(17);
        slogan.setTextColor(WHITE);
        slogan.setPadding(0, 15, 0, 25);
        root.addView(slogan);

        TextView search = new TextView(this);
        search.setText("🔍  Ҷустуҷӯи ҷойи кор...");
        search.setTextSize(16);
        search.setTextColor(WHITE);
        search.setGravity(Gravity.CENTER_VERTICAL);
        search.setPadding(18, 18, 18, 18);
        search.setBackgroundColor(Color.rgb(20, 35, 55));
        root.addView(search);

        TextView title = new TextView(this);
        title.setText("Категорияҳои кор");
        title.setTextSize(22);
        title.setTextColor(WHITE);
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 30, 0, 15);
        root.addView(title);

        String[] categories = {
            "💻  IT ва технология",
            "🏢  Кори офисӣ",
            "🏗️  Сохтмон",
            "🍽️  Ресторан ва кафе",
            "🚚  Расондани мол",
            "📚  Маориф",
            "🏥  Тиб ва тандурустӣ"
        };

        for (String category : categories) {
            TextView item = new TextView(this);
            item.setText(category);
            item.setTextSize(16);
            item.setTextColor(WHITE);
            item.setPadding(18, 17, 18, 17);
            item.setBackgroundColor(Color.rgb(16, 29, 48));

            LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                    -1, -2
                );
            params.setMargins(0, 0, 0, 10);
            root.addView(item, params);
        }

        setContentView(root);
    }
}
