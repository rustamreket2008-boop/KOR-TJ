package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;

import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;

import java.util.concurrent.TimeUnit;

public class LoginActivity extends Activity {

    private final int BG = Color.rgb(5, 11, 22);
    private final int BLUE = Color.rgb(25, 135, 255);
    private final int WHITE = Color.WHITE;

    private FirebaseAuth auth;

    private EditText phoneInput;
    private EditText codeInput;
    private Button sendButton;
    private Button verifyButton;
    private TextView status;

    private String verificationId;

    private GradientDrawable shape(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(18);
        return d;
    }

    private TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    private EditText makeInput(String hint, int type) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setTextColor(WHITE);
        e.setHintTextColor(Color.GRAY);
        e.setInputType(type);
        e.setSingleLine(true);
        e.setPadding(18, 12, 18, 12);
        e.setBackground(shape(Color.rgb(17, 31, 51)));

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(-1, -2);

        p.setMargins(0, 10, 0, 10);
        return e;
    }

    private Button makeButton(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(WHITE);
        b.setAllCaps(false);
        b.setBackground(shape(BLUE));
        return b;
    }

    private void showMessage(String message) {
        Toast.makeText(
                this,
                message,
                Toast.LENGTH_LONG
        ).show();
    }

    private void sendCode() {
        String phone = phoneInput.getText().toString().trim();

        if (!phone.startsWith("+") || phone.length() < 10) {
            showMessage("Рақамро бо формати +992 ворид кунед");
            return;
        }

        sendButton.setEnabled(false);
        status.setText("Ирсоли SMS-код...");

        PhoneAuthOptions options =
                PhoneAuthOptions.newBuilder(auth)
                        .setPhoneNumber(phone)
                        .setTimeout(60L, TimeUnit.SECONDS)
                        .setActivity(this)
                        .setCallbacks(
                                new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                                    @Override
                                    public void onVerificationCompleted(
                                            PhoneAuthCredential credential) {

                                        signIn(credential);
                                    }

                                    @Override
                                    public void onVerificationFailed(
                                            FirebaseException e) {

                                        sendButton.setEnabled(true);
                                        status.setText("Хатогӣ ҳангоми ирсоли код");

                                        showMessage(
                                                e.getMessage() == null
                                                        ? "Рақам тасдиқ нашуд"
                                                        : e.getMessage()
                                        );
                                    }

                                    @Override
                                    public void onCodeSent(
                                            String id,
                                            PhoneAuthProvider.ForceResendingToken token) {

                                        verificationId = id;

                                        codeInput.setVisibility(
                                                android.view.View.VISIBLE
                                        );

                                        verifyButton.setVisibility(
                                                android.view.View.VISIBLE
                                        );

                                        status.setText(
                                                "SMS-код фиристода шуд"
                                        );

                                        sendButton.setEnabled(true);

                                        showMessage(
                                                "Коди SMS-ро ворид кунед"
                                        );
                                    }
                                }
                        )
                        .build();

        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    private void verifyCode() {
        String code = codeInput.getText().toString().trim();

        if (verificationId == null) {
            showMessage("Аввал SMS-кодро дархост кунед");
            return;
        }

        if (code.length() != 6) {
            showMessage("Коди 6-рақамаро ворид кунед");
            return;
        }

        PhoneAuthCredential credential =
                PhoneAuthProvider.getCredential(
                        verificationId,
                        code
                );

        signIn(credential);
    }

    private void signIn(PhoneAuthCredential credential) {
        verifyButton.setEnabled(false);
        status.setText("Тасдиқи аккаунт...");

        auth.signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {

                    verifyButton.setEnabled(true);

                    if (task.isSuccessful()) {
                        showMessage("Воридшавӣ муваффақ шуд!");

                        Intent intent = new Intent(
                                LoginActivity.this,
                                HomeActivity.class
                        );

                        intent.setFlags(
                                Intent.FLAG_ACTIVITY_NEW_TASK
                                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
                        );

                        startActivity(intent);
                        finish();

                    } else {
                        status.setText("Код нодуруст аст");

                        showMessage(
                                task.getException() == null
                                        ? "Хатогӣ ҳангоми воридшавӣ"
                                        : task.getException().getMessage()
                        );
                    }
                });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        auth = FirebaseAuth.getInstance();

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(25, 30, 25, 30);
        root.setBackgroundColor(BG);

        TextView logo = makeText("KOR.TJ", 38, BLUE);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView subtitle = makeText(
                "Платформаи ҷустуҷӯи кор дар Тоҷикистон",
                14, Color.LTGRAY
        );
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 8, 0, 25);
        root.addView(subtitle);

        TextView title = makeText(
                "Воридшавӣ ба аккаунт",
                22, WHITE
        );
        title.setGravity(Gravity.CENTER);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        phoneInput = makeInput(
                "Рақами телефон: +992...",
                3
        );
        root.addView(phoneInput);

        sendButton = makeButton("ИРСОЛИ SMS-КОД");
        root.addView(sendButton);

        codeInput = makeInput(
                "Коди 6-рақама",
                2
        );
        codeInput.setVisibility(android.view.View.GONE);
        root.addView(codeInput);

        verifyButton = makeButton("ТАСДИҚ КАРДАН");
        verifyButton.setVisibility(android.view.View.GONE);
        root.addView(verifyButton);

        status = makeText("", 14, Color.LTGRAY);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 15, 0, 10);
        root.addView(status);

        TextView register = makeText(
                "Ҳоло ҳисоб надоред? Бақайдгирӣ",
                15, BLUE
        );
        register.setGravity(Gravity.CENTER);
        register.setPadding(0, 22, 0, 10);
        root.addView(register);

        sendButton.setOnClickListener(v -> sendCode());

        verifyButton.setOnClickListener(v -> verifyCode());

        register.setOnClickListener(v ->
                startActivity(new Intent(
                        LoginActivity.this,
                        RegisterActivity.class
                ))
        );

        setContentView(root);
    }
}
