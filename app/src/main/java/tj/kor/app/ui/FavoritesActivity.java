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

import java.util.ArrayList;
import java.util.List;

import tj.kor.app.data.FavoriteRepository;
import tj.kor.app.models.Favorite;

public class FavoritesActivity extends Activity {

    private final int bg = Color.rgb(5, 11, 22);
    private final int blue = Color.rgb(25, 135, 255);
    private final int white = Color.WHITE;

    private LinearLayout list;
    private TextView loading;

    private final List<Favorite> favorites =
            new ArrayList<>();

    private TextView makeText(
            String value, int size, int color
    ) {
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

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private void openJob(Favorite favorite) {
        Intent intent = new Intent(
                this, JobDetailsActivity.class
        );

        intent.putExtra(
                "job_title", safe(favorite.getJobTitle())
        );
        intent.putExtra(
                "company", safe(favorite.getCompanyName())
        );
        intent.putExtra(
                "city", safe(favorite.getCity())
        );
        intent.putExtra(
                "salary", safe(favorite.getSalary())
        );

        startActivity(intent);
    }

    private void loadFavorites() {
        list.removeAllViews();
        loading.setVisibility(View.VISIBLE);
        loading.setText("Бор шуда истодааст...");

        FavoriteRepository.loadFavorites(
                new FavoriteRepository.FavoritesCallback() {

            @Override
            public void onSuccess(List<Favorite> result) {
                favorites.clear();
                favorites.addAll(result);

                loading.setVisibility(View.GONE);
                showFavorites();
            }

            @Override
            public void onError(Exception error) {
                loading.setVisibility(View.VISIBLE);
                loading.setText(
                        "Хатогӣ: " + error.getMessage()
                );
            }
        });
    }

    private void showFavorites() {
        list.removeAllViews();

        if (favorites.isEmpty()) {
            showEmpty();
            return;
        }

        for (Favorite favorite : favorites) {
            addFavorite(favorite);
        }
    }

    private void addFavorite(Favorite favorite) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 16, 18, 16);
        card.setBackground(shape(Color.rgb(17, 31, 51)));
        card.setClickable(true);
        card.setFocusable(true);

        TextView name = makeText(
                safe(favorite.getJobTitle()),
                19, white
        );
        name.setTypeface(null, Typeface.BOLD);

        TextView company = makeText(
                "🏢 " + safe(favorite.getCompanyName()),
                14, Color.LTGRAY
        );

        TextView city = makeText(
                "📍 " + safe(favorite.getCity()),
                14, Color.LTGRAY
        );

        TextView salary = makeText(
                "💰 " + safe(favorite.getSalary()),
                16, blue
        );

        Button remove = new Button(this);
        remove.setText("Хориҷ кардан");
        remove.setTextColor(white);
        remove.setAllCaps(false);
        remove.setBackground(shape(Color.rgb(180, 45, 60)));

        card.addView(name);
        card.addView(company);
        card.addView(city);
        card.addView(salary);
        card.addView(remove);

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, 14);

        list.addView(card, p);

        card.setOnClickListener(v -> openJob(favorite));

        remove.setOnClickListener(v -> {
            remove.setEnabled(false);

            FavoriteRepository.removeFavoriteFromCloud(
                    favorite.getId(),
                    new FavoriteRepository.ActionCallback() {

                @Override
                public void onSuccess() {
                    Toast.makeText(
                            FavoritesActivity.this,
                            "Аз дӯстдоштаҳо хориҷ шуд",
                            Toast.LENGTH_SHORT
                    ).show();

                    loadFavorites();
                }

                @Override
                public void onError(Exception error) {
                    remove.setEnabled(true);

                    Toast.makeText(
                            FavoritesActivity.this,
                            "Хатогӣ: " + error.getMessage(),
                            Toast.LENGTH_LONG
                    ).show();
                }
            });
        });
    }

    private void showEmpty() {
        TextView empty = makeText(
                "❤️\n\nҲоло ҷойи кори дӯстдошта надоред.\n"
                + "Вакансияҳои писандидаатон дар ин ҷо пайдо мешаванд.",
                17, Color.LTGRAY
        );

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
                "❤️ Дӯстдоштаҳо", 25, white
        );
        title.setTypeface(null, Typeface.BOLD);
        title.setPadding(0, 22, 0, 18);
        root.addView(title);

        loading = makeText(
                "Бор шуда истодааст...",
                15, Color.LTGRAY
        );
        root.addView(loading);

        ScrollView scroll = new ScrollView(this);

        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);

        scroll.addView(list);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(-1, 0, 1)
        );

        setContentView(root);
        loadFavorites();
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (list != null) {
            loadFavorites();
        }
    }
}
