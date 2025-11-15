package com.example.mobile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class activity_game1 extends AppCompatActivity {

    private TextView tvQuestion, tvResult;
    private EditText etAnswer;
    private Button btnSubmit, btnNext, btnBack;

    private String[] questions = {
            "Apa yang harus kita lakukan sebelum makan? 🍎",
            "Apa yang kita hirup untuk bernapas? 🌬️",
            "Apa warna paru-paru yang sehat? 🫁"
    };

    private String[] answers = {
            "cuci tangan",
            "udara",
            "merah muda"
    };

    private int currentQuestion = 0;
    private int score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvQuestion = findViewById(R.id.tvQuestion);
        tvResult = findViewById(R.id.tvResult);
        etAnswer = findViewById(R.id.etAnswer);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnNext = findViewById(R.id.btnNext);
        btnBack = findViewById(R.id.btnBack);

        showQuestion();

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkAnswer();
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextQuestion();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(activity_game1.this, MainActivity.class));
                finish();
            }
        });
    }

    private void showQuestion() {
        if (currentQuestion < questions.length) {
            tvQuestion.setText(questions[currentQuestion]);
            etAnswer.setText("");
            tvResult.setText("");
            btnNext.setVisibility(View.GONE);
        } else {
            // Game finished
            Intent intent = new Intent(activity_game1.this, activity_game_result.class);
            intent.putExtra("SCORE", score);
            intent.putExtra("TOTAL_QUESTIONS", questions.length);
            intent.putExtra("GAME_TYPE", "Tebak Gambar");
            startActivity(intent);
            finish();
        }
    }

    private void checkAnswer() {
        String userAnswer = etAnswer.getText().toString().toLowerCase().trim();
        String correctAnswer = answers[currentQuestion].toLowerCase();

        if (userAnswer.equals(correctAnswer)) {
            score++;
            tvResult.setText("Benar! 🎉\nJawaban: " + answers[currentQuestion]);
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            tvResult.setText("Hampir benar! 😊\nJawaban yang tepat: " + answers[currentQuestion]);
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }
        btnNext.setVisibility(View.VISIBLE);
    }

    private void nextQuestion() {
        currentQuestion++;
        showQuestion();

    }
}