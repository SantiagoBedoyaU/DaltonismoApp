package com.example.daltonismo;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


import com.example.daltonismo.model.ColorQuestion;
import com.example.daltonismo.utils.ColorData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestActivity extends AppCompatActivity {

    private FrameLayout colorDisplay;
    private RadioGroup optionsGroup;
    private RadioButton option1, option2, option3, option4;
    private Button nextButton;

    private List<ColorQuestion> questions;
    private int currentQuestionIndex = 0;
    private List<String> userAnswers = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test);

        colorDisplay = findViewById(R.id.colorDisplay);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        nextButton = findViewById(R.id.nextButton);

        questions = ColorData.getAllQuestions();
        Collections.shuffle(questions);

        loadQuestion();

        nextButton.setOnClickListener(v -> {
            int selectedId = optionsGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(this, "Please select an option", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedRadio = findViewById(selectedId);
            userAnswers.add(selectedRadio.getText().toString());

            currentQuestionIndex++;

            if (currentQuestionIndex < questions.size()) {
                loadQuestion();
            } else {
                // Termina y pasa a ResultActivity
                Intent intent = new Intent(TestActivity.this, ResultActivity.class);
                intent.putStringArrayListExtra("userAnswers", new ArrayList<>(userAnswers));
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuestion() {
        optionsGroup.clearCheck();

        ColorQuestion question = questions.get(currentQuestionIndex);
        colorDisplay.setBackgroundColor(question.getColor());

        List<String> originalOptions = new ArrayList<>(question.getOptions());
        Collections.shuffle(originalOptions);  // Desordenar las opciones

        // Asignar texto desordenado a los RadioButtons
        option1.setText(originalOptions.get(0));
        option2.setText(originalOptions.get(1));
        option3.setText(originalOptions.get(2));
        option4.setText(originalOptions.get(3));
    }
}
