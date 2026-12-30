package com.example.my_project;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Chronometer;
import android.content.SharedPreferences;
import android.os.SystemClock;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.Time;

public class activity_time extends AppCompatActivity {


    private Button btn_backpj;
    private Button btn_start;
    private Button btn_stop;
    protected Chronometer chronometer;
    private SharedPreferences prefs;
    private long time;
    private boolean running = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_time);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.time_pj), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        chronometer = findViewById(R.id.chronometer);
        prefs = getSharedPreferences("stopwatch", MODE_PRIVATE);
        btn_backpj = findViewById(R.id.btn_backpj_main);
        btn_start = findViewById(R.id.btn_start);
        btn_stop = findViewById(R.id.btn_stop);

        btn_backpj.setOnClickListener(view -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });
        btn_start.setOnClickListener(view -> {
            startStopwatch();
        });
        btn_stop.setOnClickListener(view -> {
            stopStopwatch();
        });

    }
    @Override
    protected void onStart() {
        super.onStart();
        running = prefs.getBoolean("running", false);
        time = prefs.getLong("elapsed", 0);

        if (running) {
            chronometer.setBase(prefs.getLong("base", SystemClock.elapsedRealtime()));
            chronometer.start();
        } else {
            chronometer.setBase(SystemClock.elapsedRealtime() - time);
        }
    }




    private void startStopwatch() {
        if (!running) {
            chronometer.setBase(SystemClock.elapsedRealtime() - time);
            chronometer.start();
            running = true;
            prefs.edit()
                    .putLong("base", chronometer.getBase())
                    .putBoolean("running", true)
                    .apply();
        }
    }
    private void stopStopwatch() {
        if (running) {
            time = SystemClock.elapsedRealtime() - chronometer.getBase();
            chronometer.stop();
            running = false;
            prefs.edit().putLong("elapsed", time).apply();
            prefs.edit()
                    .putLong("lastTime", time)
                    .putLong("elapsed", 0)
                    .apply();
            time = 0;
            chronometer.setBase(SystemClock.elapsedRealtime());
        }
    }


}