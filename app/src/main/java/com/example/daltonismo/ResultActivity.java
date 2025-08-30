package com.example.daltonismo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.daltonismo.model.ColorQuestion;
import com.example.daltonismo.utils.ColorData;

import java.util.List;

public class ResultActivity extends AppCompatActivity {

    private TextView scoreText, analysisText;
    private Button restartBtn;

    private List<ColorQuestion> allQuestions;
    private List<String> userAnswers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        scoreText = findViewById(R.id.scoreText);
        analysisText = findViewById(R.id.analysisText);
        restartBtn = findViewById(R.id.restartBtn);

        userAnswers = getIntent().getStringArrayListExtra("userAnswers");
        allQuestions = ColorData.getAllQuestions();

        analyzeResults();

        restartBtn.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void analyzeResults() {
        int total = allQuestions.size();
        int correct = 0;

        // Categorías de error
        int redGreenErrors = 0;
        int blueYellowErrors = 0;
        int generalErrors = 0;

        for (int i = 0; i < total; i++) {
            ColorQuestion q = allQuestions.get(i);
            String userAnswer = userAnswers.get(i);
            String correctAnswer = q.getCorrectName();

            if (userAnswer.equalsIgnoreCase(correctAnswer)) {
                correct++;
            } else {
                // Categorizar errores
                String hex = String.format("#%02X%02X%02X", q.getColor() >> 16 & 0xFF, q.getColor() >> 8 & 0xFF, q.getColor() & 0xFF);

                if (hex.matches("#(FF|C8|96)0000") || hex.matches("#00(FF|C8|96)00") || correctAnswer.equals("Rojo") || correctAnswer.equals("Verde") || correctAnswer.equals("Marrón") || correctAnswer.equals("Amarillo")) {
                    redGreenErrors++;
                } else if (correctAnswer.equals("Blue") || correctAnswer.equals("Amarillo")) {
                    blueYellowErrors++;
                } else {
                    generalErrors++;
                }
            }
        }

        int scorePercent = (correct * 100) / total;
        scoreText.setText(getString(R.string.your_score) + " " + scorePercent + "%");

        // Análisis de errores
        StringBuilder analysis = new StringBuilder();
        if (redGreenErrors >= 3) {
            analysis.append("- Se ha detectado un posible daltonismo rojo-verde.\n");
        }
        if (blueYellowErrors >= 2) {
            analysis.append("- Se ha detectado un posible daltonismo azul-amarillo.\n");
        }
        if (generalErrors >= 3) {
            analysis.append("- Se detectó confusión general en los colores. Posible daltonismo total..\n");
        }

        if (analysis.length() == 0) {
            analysis.append("- No se detectaron signos significativos de daltonismo..");
        } else {
            analysis.append("\nConsulte a un especialista para obtener un diagnóstico oficial.");
        }

        analysisText.setText(analysis.toString());
    }
}
