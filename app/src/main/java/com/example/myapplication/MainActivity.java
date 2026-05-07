package com.example.myapplication;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    View view;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        view = findViewById(R.id.view);
        MonTimer timer = new MonTimer();
        timer.start();
    }
    private class MonTimer extends CountDownTimer{

        int r;
        int v;
        int b;
        public MonTimer() {
            super(20000, 200);
            int r = 0;
            int b = 0;
            int v =0;
        }

        @Override
        public void onTick(long millisUntilFinished) {
            r += 20;
            v += 8;
            b += 14;
            view.setBackgroundColor(Color.rgb(r,v,b));
        }

        @Override
        public void onFinish() {

        }
    }
}