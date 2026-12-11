
package com.fahimaladnan.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout main;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setPadding(25, 35, 25, 25);
        main.setBackgroundColor(Color.rgb(12, 25, 48));

        TextView title = new TextView(this);
        title.setText("ফাহিম আল আদনান");
        title.setTextColor(Color.WHITE);
        title.setTextSize(26);
        title.setGravity(Gravity.CENTER);
        main.addView(title);

        addButton("শিক্ষার্থী তালিকা");
        addButton("উপস্থিতি");
        addButton("বেতন ও বকেয়া");
        addButton("আয়-ব্যয়ের হিসাব");

        setContentView(main);
    }

    void addButton(String name) {
        Button button = new Button(this);
        button.setText(name);
        main.addView(button);
    }
}
