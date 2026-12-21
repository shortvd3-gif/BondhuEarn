package com.bondhu.earn;

import android.app.;
import android.os.;
import android.graphics.Color;
import android.view.;
import android.widget.;

public class MainActivity extends Activity {

int purple = Color.rgb(35, 15, 65);
int gold = Color.rgb(255, 190, 60);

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
