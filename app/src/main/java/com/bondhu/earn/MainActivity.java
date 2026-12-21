package com.bondhu.earn;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends Activity {

    FirebaseAuth auth;
    FirebaseFirestore db;
    LinearLayout layout;

    int purple = Color.rgb(35, 15, 65);
    int gold = Color.rgb(255, 190, 60);

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        if (auth.getCurrentUser() != null) {
            home();
        } else {
            login();
        }
    }

    void setup() {
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(25, 35, 25, 25);
        layout.setBackgroundColor(purple);

        ScrollView scroll = new ScrollView(this);
        scroll.addView(layout);
        setContentView(scroll);
    }

    void title(String text) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextColor(gold);
        t.setTextSize(27);
        t.setGravity(Gravity.CENTER);
        t.setPadding(0, 20, 0, 30);
        layout.addView(t);
    }

    EditText input(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setHintTextColor(Color.LTGRAY);
        e.setTextColor(Color.WHITE);
        layout.addView(e);
        return e;
    }

    void button(String text, Runnable action) {
        Button b = new Button(this);
        b.setText(text);
        b.setTextColor(Color.BLACK);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(gold)
        );
        layout.addView(b);
        b.setOnClickListener(v -> action.run());
    }

    void login() {
        setup();
        title("BONDHU EARN PRO");

        EditText email = input("Email address");
        EditText pass = input("Password");
        pass.setInputType(129);

        button("LOGIN", () -> {
            auth.signInWithEmailAndPassword(
                email.getText().toString(),
                pass.getText().toString()
            ).addOnSuccessListener(r -> home())
             .addOnFailureListener(e -> msg(e.getMessage()));
        });

        button("CREATE ACCOUNT", () -> register());
    }

    void register() {
        setup();
        title("CREATE ACCOUNT");

        EditText email = input("Email");
        EditText pass = input("Password (minimum 6 characters)");

        button("REGISTER", () -> {
            auth.createUserWithEmailAndPassword(
                email.getText().toString(),
                pass.getText().toString()
            ).addOnSuccessListener(r -> {
                String uid = auth.getCurrentUser().getUid();

                Map<String,Object> data = new HashMap<>();
                data.put("points", 0);
                data.put("email", email.getText().toString());

                db.collection("users").document(uid)
                  .set(data)
                  .addOnSuccessListener(x -> home())
                  .addOnFailureListener(e -> msg(e.getMessage()));

            }).addOnFailureListener(e -> msg(e.getMessage()));
        });

        button("BACK TO LOGIN", () -> login());
    }

    void home() {
        setup();
        title("BONDHU EARN PRO");

        TextView welcome = new TextView(this);
        welcome.setText("Welcome to your earning dashboard");
        welcome.setTextColor(Color.WHITE);
        welcome.setTextSize(18);
        layout.addView(welcome);

        button("WATCH ADS", () ->
            msg("Rewarded ads will be enabled after AdMob approval.")
        );

        button("MY WALLET", () ->
            msg("Wallet is being connected.")
        );

        button("WITHDRAW", () ->
            msg("Withdrawal service is being connected.")
        );

        button("PROFILE", () ->
            msg(auth.getCurrentUser().getEmail())
        );

        button("LOGOUT", () -> {
            auth.signOut();
            login();
        });
    }

    void msg(String text) {
        Toast.makeText(this, text, Toast.LENGTH_LONG).show();
    }
}
