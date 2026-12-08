package tj.kor.app.utils;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

public class AppUtils {

    public static void showMessage(
            Context context, String message) {

        Toast.makeText(
                context,
                message,
                Toast.LENGTH_SHORT
        ).show();
    }

    public static GradientDrawable makeBackground(
            int color, int radius) {

        GradientDrawable drawable =
                new GradientDrawable();

        drawable.setColor(color);
        drawable.setCornerRadius(radius);

        return drawable;
    }

    public static void finishPage(Activity activity) {
        activity.finish();
    }

    public static void setBackground(
            View view, int color, int radius) {

        view.setBackground(
                makeBackground(color, radius)
        );
    }

    private AppUtils() {
    }
}
