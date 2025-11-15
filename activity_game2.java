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

public class activity_game2 extends AppCompatActivity {

    private TextView tvEmojiQuestion, tvQuestionText, tvEmojiResult;
    private EditText etEmojiAnswer;
    private Button btnSubmitEmoji, btnNextEmoji, btnBack;

    private String[] emojiQuestions = {
            "🧼 + 🤲",
            "🍎 + 🍊",
            "😴 + 🛏️"
    };

    private String[] emojiQuestionTexts = {
            "Apa yang kita lakukan dengan sabun dan tangan?",
            "Apa yang sehat untuk dimakan?",
            "Apa yang kita butuhkan untuk istirahat?"
    };

    private String[] emojiAnswers = {
            "cuci tangan",
            "buah",
            "tidur"
    };

    private int currentQuestion = 0;
    private int score = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvEmojiQuestion = findViewById(R.id.tvEmojiQuestion);
        tvQuestionText = findViewById(R.id.tvQuestionText);
        tvEmojiResult = findViewById(R.id.tvEmojiResult);
        etEmojiAnswer = findViewById(R.id.etEmojiAnswer);
        btnSubmitEmoji = findViewById(R.id.btnSubmitEmoji);
        btnNextEmoji = findViewById(R.id.btnNextEmoji);
        btnBack = findViewById(R.id.btnBack);

        showEmojiQuestion();

        btnSubmitEmoji.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkEmojiAnswer();
            }
        });

        btnNextEmoji.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                nextEmojiQuestion();
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(activity_game2.this, MainActivity.class));
                finish();
            }
        });
    }

    private void showEmojiQuestion() {
        if (currentQuestion < emojiQuestions.length) {
            tvEmojiQuestion.setText(emojiQuestions[currentQuestion]);
            tvQuestionText.setText(emojiQuestionTexts[currentQuestion]);
            etEmojiAnswer.setText("");
            tvEmojiResult.setText("");
            btnNextEmoji.setVisibility(View.GONE);
        } else {
            // Game finished
            Intent intent = new Intent(activity_game2.this, activity_game_result.class);
            intent.putExtra("SCORE", score);
            intent.putExtra("TOTAL_QUESTIONS", emojiQuestions.length);
            intent.putExtra("GAME_TYPE", "Emoji Kuis");
            startActivity(intent);
            finish();
        }
    }

    private void checkEmojiAnswer() {
        String userAnswer = etEmojiAnswer.getText().toString().toLowerCase().trim();
        String correctAnswer = emojiAnswers[currentQuestion].toLowerCase();

        if (userAnswer.equals(correctAnswer)) {
            score++;
            tvEmojiResult.setText("Hebat! 🎉\nJawaban: " + emojiAnswers[currentQuestion]);
            tvEmojiResult.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            tvEmojiResult.setText("Ayo coba lagi! 😊\nJawaban: " + emojiAnswers[currentQuestion]);
            tvEmojiResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }

        btnNextEmoji.setVisibility(View.VISIBLE);
    }

    private void nextEmojiQuestion() {
        currentQuestion++;
        showEmojiQuestion();
    }
}