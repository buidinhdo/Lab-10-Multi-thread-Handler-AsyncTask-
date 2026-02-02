package com.example.lab10_multi_threadhandler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ProgressBar progressBar;
    Button btnStart;

    // Handler gắn với Main (UI) Thread
    Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        progressBar = findViewById(R.id.progressBar);
        btnStart = findViewById(R.id.btnStart);

        btnStart.setOnClickListener(v -> startDownload());
    }

    private void startDownload() {
        progressBar.setProgress(0);

        // Tạo Thread riêng (Worker Thread)
        Thread thread = new Thread(() -> {

            for (int i = 0; i <= 100; i++) {
                int progress = i;

                // Cập nhật UI thông qua Handler
                handler.post(() -> progressBar.setProgress(progress));

                try {
                    Thread.sleep(100); // giả lập download chậm
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            // Thông báo khi hoàn thành
            handler.post(() ->
                    Toast.makeText(
                            MainActivity.this,
                            "Download hoàn thành!",
                            Toast.LENGTH_SHORT
                    ).show()
            );
        });

        thread.start();
    }
}
