package com.example.monapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView texte = new TextView(this);
        texte.setText("Bonjour ! Mon premier APK 🎉");
        texte.setTextSize(24);
        texte.setGravity(Gravity.CENTER);
        setContentView(texte);
    }
}
