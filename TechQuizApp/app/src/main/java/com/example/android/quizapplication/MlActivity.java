package com.example.android.quizapplication;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.design.widget.FloatingActionButton;
import android.support.v7.app.AppCompatActivity;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * MlActivity — Machine Learning Quiz
 *
 * Q1  - Radio    : Data can be quantitative or ___ (Correct: qualitative / strings)
 * Q2  - Radio    : Not a kernel function in SVM (Correct: regression)
 * Q3  - Checkbox : Types of machine learning (Correct: Supervised + Unsupervised)
 * Q4  - EditText : Algorithm identification from image (Correct: decision tree)
 * Q5  - Radio    : Supervised learning algorithm (Correct: Linear Regression)
 * Q6  - EditText : What does CNN stand for? (Correct: convolutional neural network)
 * Q7  - Radio    : Overfitting solution (Correct: Regularization)
 * Q8  - EditText : Full form of NLP (Correct: natural language processing)
 * Q9  - Radio    : Clustering algorithm (Correct: K-Means)
 * Q10 - Radio    : Reinforcement learning element (Correct: Reward)
 *
 * Structure mirrors MadActivity — same FAB pattern and scoring logic.
 */
public class MlActivity extends AppCompatActivity {

    String doBetter = "You can do better!" +
            System.getProperty("line.separator") +
            System.getProperty("line.separator") + "Try again?";
    String poor = "Brush up your knowledge, maybe?";
    String congrats = "Well done!" + System.getProperty("line.separator")
            + System.getProperty("line.separator") + "You are awesome!";

    RadioButton question1_choice1, question1_choice2, question1_choice3, question1_choice4;
    RadioButton question2_choice1, question2_choice2, question2_choice3, question2_choice4;
    CheckBox question3_choice1, question3_choice2, question3_choice3, question3_choice4;
    EditText question4_answer;
    RadioButton question5_choice1, question5_choice2, question5_choice3, question5_choice4;
    EditText question6_answer;
    RadioButton question7_choice1, question7_choice2, question7_choice3, question7_choice4;
    EditText question8_answer;
    RadioButton question9_choice1, question9_choice2, question9_choice3, question9_choice4;
    RadioButton question10_choice1, question10_choice2, question10_choice3, question10_choice4;

    int final_score = 0;
    int high_score = 0;

    private Boolean isFabOpen = false;
    private FloatingActionButton fab, fab1, fab2, fab3;
    private Animation fab_open, fab_close, rotate_forward, rotate_backward;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ml);

        fab  = findViewById(R.id.fab);
        fab1 = findViewById(R.id.fab1);
        fab2 = findViewById(R.id.fab2);
        fab3 = findViewById(R.id.fab3);

        question1_choice1  = findViewById(R.id.question1_choice1);
        question1_choice2  = findViewById(R.id.question1_choice2);
        question1_choice3  = findViewById(R.id.question1_choice3);
        question1_choice4  = findViewById(R.id.question1_choice4);
        question2_choice1  = findViewById(R.id.question2_choice1);
        question2_choice2  = findViewById(R.id.question2_choice2);
        question2_choice3  = findViewById(R.id.question2_choice3);
        question2_choice4  = findViewById(R.id.question2_choice4);
        question3_choice1  = findViewById(R.id.question3_choice1);
        question3_choice2  = findViewById(R.id.question3_choice2);
        question3_choice3  = findViewById(R.id.question3_choice3);
        question3_choice4  = findViewById(R.id.question3_choice4);
        question4_answer   = findViewById(R.id.question4_answer);
        question5_choice1  = findViewById(R.id.question5_choice1);
        question5_choice2  = findViewById(R.id.question5_choice2);
        question5_choice3  = findViewById(R.id.question5_choice3);
        question5_choice4  = findViewById(R.id.question5_choice4);
        question6_answer   = findViewById(R.id.question6_answer);
        question7_choice1  = findViewById(R.id.question7_choice1);
        question7_choice2  = findViewById(R.id.question7_choice2);
        question7_choice3  = findViewById(R.id.question7_choice3);
        question7_choice4  = findViewById(R.id.question7_choice4);
        question8_answer   = findViewById(R.id.question8_answer);
        question9_choice1  = findViewById(R.id.question9_choice1);
        question9_choice2  = findViewById(R.id.question9_choice2);
        question9_choice3  = findViewById(R.id.question9_choice3);
        question9_choice4  = findViewById(R.id.question9_choice4);
        question10_choice1 = findViewById(R.id.question10_choice1);
        question10_choice2 = findViewById(R.id.question10_choice2);
        question10_choice3 = findViewById(R.id.question10_choice3);
        question10_choice4 = findViewById(R.id.question10_choice4);

        ScrollView view = findViewById(R.id.scroll_view);
        view.setDescendantFocusability(ViewGroup.FOCUS_BEFORE_DESCENDANTS);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                v.requestFocusFromTouch();
                return false;
            }
        });

        fab_open        = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fab_open);
        fab_close       = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fab_close);
        rotate_forward  = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.rotate_forward);
        rotate_backward = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.rotate_backward);

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isFabOpen) {
                    fab.startAnimation(rotate_backward);
                    fab1.setVisibility(View.INVISIBLE);
                    fab2.setVisibility(View.INVISIBLE);
                    fab3.setVisibility(View.INVISIBLE);
                    fab1.setClickable(false);
                    fab2.setClickable(false);
                    fab3.setClickable(false);
                    isFabOpen = false;
                } else {
                    fab.startAnimation(rotate_forward);
                    fab1.setVisibility(View.VISIBLE);
                    fab2.setVisibility(View.VISIBLE);
                    fab3.setVisibility(View.VISIBLE);
                    fab1.setClickable(true);
                    fab2.setClickable(true);
                    fab3.setClickable(true);
                    isFabOpen = true;
                }
            }
        });

        fab1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Scoring logic — update correct answers to match your strings.xml options
                if (question1_choice1.isChecked()) final_score++; // strings
                if (question2_choice1.isChecked()) final_score++; // regression
                if (question3_choice1.isChecked() && question3_choice2.isChecked()
                        && !question3_choice3.isChecked() && !question3_choice4.isChecked())
                    final_score++;
                if (question4_answer.getText().toString().toLowerCase().equals("decision tree"))
                    final_score++;
                if (question5_choice1.isChecked()) final_score++;
                if (question6_answer.getText().toString().toLowerCase().equals("convolutional neural network"))
                    final_score++;
                if (question7_choice2.isChecked()) final_score++;
                if (question8_answer.getText().toString().toLowerCase().equals("natural language processing"))
                    final_score++;
                if (question9_choice1.isChecked()) final_score++;
                if (question10_choice3.isChecked()) final_score++;

                LayoutInflater inflater = (LayoutInflater)
                        MlActivity.this.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                View layout = inflater.inflate(R.layout.popup, null);

                if (final_score <= 3) {
                    ((TextView) layout.findViewById(R.id.popup)).setText(poor);
                } else if (final_score <= 9) {
                    ((TextView) layout.findViewById(R.id.popup)).setText(doBetter);
                } else {
                    ((TextView) layout.findViewById(R.id.popup)).setText(congrats);
                }

                float density = MlActivity.this.getResources().getDisplayMetrics().density;
                final PopupWindow pw = new PopupWindow(layout, (int) density * 350, (int) density * 400, true);
                pw.setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                pw.setOutsideTouchable(true);
                pw.showAtLocation(layout, Gravity.CENTER, 0, 0);

                Toast.makeText(getApplicationContext(), "Your Score: " + final_score, Toast.LENGTH_LONG).show();
                high_score = final_score;
                final_score = 0;
                resetAllAnswers();
            }
        });

        fab2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAllAnswers();
                Toast.makeText(MlActivity.this, "Options Reset", Toast.LENGTH_SHORT).show();
            }
        });

        fab3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sharingIntent = new Intent(android.content.Intent.ACTION_SEND);
                sharingIntent.setType("text/plain");
                String shareBody = "Hey! Love Quizzes? My highscore is " + high_score + " on ML\nCan you beat me?";
                sharingIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(sharingIntent, "Share via"));
            }
        });
    }

    private void resetAllAnswers() {
        ((RadioGroup) findViewById(R.id.radiogroup1)).clearCheck();
        ((RadioGroup) findViewById(R.id.radiogroup2)).clearCheck();
        question3_choice1.setChecked(false);
        question3_choice2.setChecked(false);
        question3_choice3.setChecked(false);
        question3_choice4.setChecked(false);
        question4_answer.setText(null);
        ((RadioGroup) findViewById(R.id.radiogroup3)).clearCheck();
        question6_answer.setText(null);
        ((RadioGroup) findViewById(R.id.radiogroup7)).clearCheck();
        question8_answer.setText(null);
        ((RadioGroup) findViewById(R.id.radiogroup9)).clearCheck();
        ((RadioGroup) findViewById(R.id.radiogroup10)).clearCheck();
        final_score = 0;
    }
}
