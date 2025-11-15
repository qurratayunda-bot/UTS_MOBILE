package com.example.mobile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class activity_game_result extends AppCompatActivity {

    private TextView tvFinalScore, tvCorrectAnswers, tvWrongAnswers, tvMessage;
    private Button btnPlayAgain, btnBackToMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvFinalScore = findViewById(R.id.tvFinalScore);
        tvCorrectAnswers = findViewById(R.id.tvCorrectAnswers);
        tvWrongAnswers = findViewById(R.id.tvWrongAnswers);
        tvMessage = findViewById(R.id.tvMessage);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnBackToMenu = findViewById(R.id.btnBackToMenu);

        // Get data from intent
        Intent intent = getIntent();
        int score = intent.getIntExtra("SCORE", 0);
        int totalQuestions = intent.getIntExtra("TOTAL_QUESTIONS", 3);
        String gameType = intent.getStringExtra("GAME_TYPE");

        // Calculate results
        int correctAnswers = score;
        int wrongAnswers = totalQuestions - score;

        // Display results
        tvFinalScore.setText("Skor Akhir: " + score + "/" + totalQuestions);
        tvCorrectAnswers.setText("Jawaban Benar: " + correctAnswers + " ✅");
        tvWrongAnswers.setText("Jawaban Salah: " + wrongAnswers + " ❌");

        String message;
        if (score == totalQuestions) {
            message = "Luar biasa! 🎉\nKamu jenius kesehatan! Semua jawaban benar!";
        } else if (score >= totalQuestions / 2) {
            message = "Bagus sekali! 😊\nKamu sudah paham tentang kesehatan!";
        } else {
            message = "Terus belajar! 🌟\nAyo main lagi dan belajar lebih banyak!";
        }
        tvMessage.setText(message);

        btnPlayAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Go back to the appropriate game
                if ("Tebak Gambar".equals(gameType)) {
                    startActivity(new Intent(activity_game_result.this, activity_game1.class));
                } else {
                    startActivity(new Intent(activity_game_result.this, activity_game2.class));
                }
                finish();
            }
        });

        btnBackToMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(activity_game_result.this, MainActivity.class));
                finish();
            }
        });
    }
}