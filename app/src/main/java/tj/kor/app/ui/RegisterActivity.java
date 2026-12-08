package tj.kor.app.ui;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class RegisterActivity extends Activity {

    private final int BG = Color.rgb(5, 11, 22);
    private final int BLUE = Color.rgb(25, 135, 255);
    private final int WHITE = Color.WHITE;

    private FirebaseAuth auth;
    private FirebaseFirestore db;

    private EditText nameInput, phoneInput, emailInput, cityInput, codeInput;
    private RadioButton worker, employer;
    private Button sendButton, verifyButton;
    private TextView status;

    private String verificationId;
    private String savedName, savedPhone, savedEmail, savedCity, savedRole;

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
        p.setMargins(0, 8, 0, 8);
        root.addView(e, p);
        return e;
    }

    private LinearLayout root;

    private void showMessage(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    private void sendCode() {
        savedName = nameInput.getText().toString().trim();
        savedPhone = phoneInput.getText().toString().trim();
        savedEmail = emailInput.getText().toString().trim();
        savedCity = cityInput.getText().toString().trim();
        savedRole = worker.isChecked() ? "Корҷӯ" : "Корфармо";

        if (savedName.isEmpty() || savedCity.isEmpty()) {
            showMessage("Ному насаб ва шаҳрро пур кунед");
            return;
        }

        if (!savedPhone.startsWith("+") || savedPhone.length() < 10) {
            showMessage("Рақамро бо формати +992 ворид кунед");
            return;
        }

        sendButton.setEnabled(false);
        status.setText("Ирсоли SMS-код...");

        PhoneAuthOptions options =
                PhoneAuthOptions.newBuilder(auth)
                        .setPhoneNumber(savedPhone)
                        .setTimeout(60L, TimeUnit.SECONDS)
                        .setActivity(this)
                        .setCallbacks(
                                new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                                    @Override
                                    public void onVerificationCompleted(
                                            PhoneAuthCredential credential) {
                                        createAccount(credential);
                                    }

                                    @Override
                                    public void onVerificationFailed(
                                            FirebaseException e) {
                                        sendButton.setEnabled(true);
                                        status.setText("Хатогӣ ҳангоми ирсоли код");
                                        showMessage(e.getMessage() == null
                                                ? "Рақам тасдиқ нашуд"
                                                : e.getMessage());
                                    }

                                    @Override
                                    public void onCodeSent(
                                            String id,
                                            PhoneAuthProvider.ForceResendingToken token) {
                                        verificationId = id;
                                        codeInput.setVisibility(View.VISIBLE);
                                        verifyButton.setVisibility(View.VISIBLE);
                                        sendButton.setEnabled(true);
                                        status.setText("SMS-код фиристода шуд");
                                        showMessage("Коди SMS-ро ворид кунед");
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
                PhoneAuthProvider.getCredential(verificationId, code);

        createAccount(credential);
    }

    private void createAccount(PhoneAuthCredential credential) {
        verifyButton.setEnabled(false);
        status.setText("Тасдиқи рақам...");

        auth.signInWithCredential(credential)
                .addOnCompleteListener(this, task -> {
                    if (!task.isSuccessful() || auth.getCurrentUser() == null) {
                        verifyButton.setEnabled(true);
                        status.setText("Тасдиқ иҷро нашуд");
                        showMessage("Код нодуруст ё мӯҳлаташ гузаштааст");
                        return;
                    }

                    String uid = auth.getCurrentUser().getUid();

                    Map<String, Object> userData = new HashMap<>();
                    userData.put("id", uid);
                    userData.put("fullName", savedName);
                    userData.put("phone", savedPhone);
                    userData.put("email", savedEmail);
                    userData.put("city", savedCity);
                    userData.put("role", savedRole);
                    userData.put("photoUrl", "");

                    db.collection("users")
                            .document(uid)
                            .set(userData)
                            .addOnSuccessListener(unused -> {
                                showMessage("Аккаунт сохта шуд!");

                                android.content.Intent intent =
                                        new android.content.Intent(
                                                RegisterActivity.this,
                                                HomeActivity.class
                                        );

                                intent.setFlags(
                                        android.content.Intent.FLAG_ACTIVITY_NEW_TASK
                                                | android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK
                                );

                                startActivity(intent);
                                finish();
                            })
                            .addOnFailureListener(error -> {
                                verifyButton.setEnabled(true);
                                status.setText("Сабти маълумот ноком шуд");
                                showMessage(error.getMessage() == null
                                        ? "Хатогӣ дар Firestore"
                                        : error.getMessage());
                            });
                });
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        ScrollView scroll = new ScrollView(this);

        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(25, 35, 25, 35);
        root.setBackgroundColor(BG);

        TextView logo = makeText("KOR.TJ", 36, BLUE);
        logo.setGravity(Gravity.CENTER);
        logo.setTypeface(null, Typeface.BOLD);
        root.addView(logo);

        TextView title = makeText("Эҷоди ҳисоби нав", 24, WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 15, 0, 20);
        title.setTypeface(null, Typeface.BOLD);
        root.addView(title);

        nameInput = makeInput("Ному насаб", 1);
        phoneInput = makeInput("Рақами телефон: +992...", 3);
        emailInput = makeInput("Email (ихтиёрӣ)", 33);
        cityInput = makeInput("Шаҳр ё ноҳия", 1);

        TextView roleTitle = makeText("Шумо кистед?", 17, WHITE);
        roleTitle.setPadding(0, 15, 0, 8);
        root.addView(roleTitle);

        RadioGroup roles = new RadioGroup(this);
        roles.setOrientation(RadioGroup.VERTICAL);

        worker = new RadioButton(this);
        worker.setText("Корҷӯ");
        worker.setTextColor(WHITE);
        worker.setChecked(true);

        employer = new RadioButton(this);
        employer.setText("Корфармо");
        employer.setTextColor(WHITE);

        roles.addView(worker);
        roles.addView(employer);
        root.addView(roles);

        sendButton = new Button(this);
        sendButton.setText("ИРСОЛИ SMS-КОД");
        sendButton.setTextColor(WHITE);
        sendButton.setAllCaps(false);
        sendButton.setBackground(shape(BLUE));
        root.addView(sendButton);

        codeInput = makeInput("Коди 6-рақама", 2);
        codeInput.setVisibility(View.GONE);

        verifyButton = new Button(this);
        verifyButton.setText("ТАСДИҚ ВА СОХТАНИ ҲИСОБ");
        verifyButton.setTextColor(WHITE);
        verifyButton.setAllCaps(false);
        verifyButton.setBackground(shape(BLUE));
        verifyButton.setVisibility(View.GONE);
        root.addView(verifyButton);

        status = makeText("", 14, Color.LTGRAY);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 15, 0, 10);
        root.addView(status);

        TextView back = makeText(
                "Аллакай ҳисоб доред? Воридшавӣ",
                15, BLUE
        );
        back.setGravity(Gravity.CENTER);
        back.setPadding(0, 20, 0, 10);
        root.addView(back);

        sendButton.setOnClickListener(v -> sendCode());
        verifyButton.setOnClickListener(v -> verifyCode());
        back.setOnClickListener(v -> finish());

        scroll.addView(root);
        setContentView(scroll);
    }
}
