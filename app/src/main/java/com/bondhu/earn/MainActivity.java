package com.bondhu.earn;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {

int purple = Color.rgb(35, 15, 65);

@Override
public void onCreate(Bundle b) {
    super.onCreate(b);

    TextView t = new TextView(this);

    t.setText("BONDHU EARN PRO\n\nAPP RUNNING SUCCESSFULLY!");

    t.setTextColor(Color.WHITE);
    t.setTextSize(24);
    t.setGravity(Gravity.CENTER);
    t.setBackgroundColor(purple);

    setContentView(t);
}

}
