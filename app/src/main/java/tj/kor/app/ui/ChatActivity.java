package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import tj.kor.app.utils.AppColors;

public class ChatActivity extends Activity {

    LinearLayout messagesLayout;
    EditText messageInput;
    ScrollView scrollView;

    String personName = "Корбар";
    String companyName = "KOR.TJ";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        personName = getIntent().getStringExtra("person_name");
        companyName = getIntent().getStringExtra("company_name");

        if (personName == null) personName = "Корбар";
        if (companyName == null) companyName = "KOR.TJ";

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(AppColors.BACKGROUND);

        // HEADER
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(18, 18, 18, 18);
        header.setBackgroundColor(AppColors.CARD);

        TextView back = new TextView(this);
        back.setText("‹");
        back.setTextSize(36);
        back.setTextColor(AppColors.BLUE);
        back.setPadding(0, 0, 20, 0);
        back.setOnClickListener(v -> finish());

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);

        TextView name = new TextView(this);
        name.setText(personName);
        name.setTextColor(Color.WHITE);
        name.setTextSize(18);
        name.setTypeface(null, Typeface.BOLD);

        TextView status = new TextView(this);
        status.setText(companyName + " • KOR.TJ");
        status.setTextColor(AppColors.TEXT_SECONDARY);
        status.setTextSize(12);

        info.addView(name);
        info.addView(status);

        header.addView(back);
        header.addView(info);

        root.addView(header);

        // MESSAGES
        scrollView = new ScrollView(this);
        messagesLayout = new LinearLayout(this);
        messagesLayout.setOrientation(LinearLayout.VERTICAL);
        messagesLayout.setPadding(14, 16, 14, 16);

        scrollView.addView(messagesLayout);

        root.addView(scrollView,
                new LinearLayout.LayoutParams(
                        -1, 0, 1));

        addMessage("Салом! Хуш омадед ба KOR.TJ.", false);
        addMessage("Салом, ман мехоҳам дар бораи ҷойи кор маълумот гирам.", true);
        addMessage("Албатта! Лутфан саволи худро нависед.", false);

        // MESSAGE INPUT
        LinearLayout bottom = new LinearLayout(this);
        bottom.setGravity(Gravity.CENTER_VERTICAL);
        bottom.setPadding(10, 10, 10, 10);
        bottom.setBackgroundColor(AppColors.CARD);

        messageInput = new EditText(this);
        messageInput.setHint("Паём нависед...");
        messageInput.setHintTextColor(AppColors.TEXT_SECONDARY);
        messageInput.setTextColor(Color.WHITE);
        messageInput.setTextSize(15);
        messageInput.setSingleLine(true);
        messageInput.setPadding(15, 12, 15, 12);
        messageInput.setBackgroundColor(AppColors.CARD_LIGHT);

        bottom.addView(messageInput,
                new LinearLayout.LayoutParams(0, 52, 1));

        Button send = new Button(this);
        send.setText("➤");
        send.setTextColor(Color.WHITE);
        send.setTextSize(18);
        send.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(AppColors.BLUE));

        LinearLayout.LayoutParams sendParams =
                new LinearLayout.LayoutParams(58, 52);
        sendParams.setMargins(8, 0, 0, 0);

        bottom.addView(send, sendParams);

        send.setOnClickListener(v -> {
            String message = messageInput.getText().toString().trim();

            if (!message.isEmpty()) {
                addMessage(message, true);
                messageInput.setText("");
            }
        });

        root.addView(bottom);

        setContentView(root);
    }

    private void addMessage(String message, boolean mine) {

        TextView bubble = new TextView(this);
        bubble.setText(message);
        bubble.setTextColor(Color.WHITE);
        bubble.setTextSize(15);
        bubble.setPadding(15, 12, 15, 12);

        if (mine) {
            bubble.setBackgroundColor(AppColors.BLUE);
        } else {
            bubble.setBackgroundColor(AppColors.CARD_LIGHT);
        }

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -2, -2);

        params.setMargins(0, 6, 0, 6);

        if (mine) {
            params.gravity = Gravity.RIGHT;
        } else {
            params.gravity = Gravity.LEFT;
        }

        bubble.setMaxWidth(
                (int) (getResources().getDisplayMetrics().widthPixels * 0.75));

        messagesLayout.addView(bubble, params);

        scrollView.post(() ->
                scrollView.fullScroll(View.FOCUS_DOWN));
    }
}
