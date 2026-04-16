package com.example.android.quizapplication;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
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
 * MadActivity — Mobile Application Development Quiz
 *
 * Contains 10 questions:
 *  Q1  - Radio    : Android nickname (Correct: Snickers)
 *  Q2  - Radio    : Not a lifecycle method (Correct: onAttach())
 *  Q3  - Checkbox : LinearLayout orientation options (Correct: Horizontal + Vertical)
 *  Q4  - EditText : Logo identification — Firebase (Correct: "firebase")
 *  Q5  - Radio    : Android kernel (Correct: Linux)
 *  Q6  - EditText : ADB full form (Correct: "android debug bridge")
 *  Q7  - Radio    : Not a Swift reserved keyword (Correct: Function)
 *  Q8  - EditText : Android initial release year (Correct: "2008")
 *  Q9  - Radio    : TimePicker second mode (Correct: Spinner)
 *  Q10 - Radio    : UI element for hidden options (Correct: Menus)
 *
 * FAB menu:
 *  fab1 (▶ send)  — Submit and score the quiz
 *  fab2 (🔄 loop) — Reset all answers
 *  fab3 (📤 share)— Share high score via Intent
 */
public class MadActivity extends AppCompatActivity {

    // Feedback messages
    String doBetter = "You can do better!" +
            System.getProperty("line.separator") +
            System.getProperty("line.separator") + "Try again?";
    String poor = "Brush up your knowledge, maybe?";
    String congrats = "Well done!" + System.getProperty("line.separator")
            + System.getProperty("line.separator") + "You are awesome!";

    // Question 1
    RadioButton question1_choice1, question1_choice2, question1_choice3, question1_choice4;
    // Question 2
    RadioButton question2_choice1, question2_choice2, question2_choice3, question2_choice4;
    // Question 3
    CheckBox question3_choice1, question3_choice2, question3_choice3, question3_choice4;
    // Question 4
    EditText question4_answer;
    // Question 5
    RadioButton question5_choice1, question5_choice2, question5_choice3, question5_choice4;
    // Question 6
    EditText question6_answer;
    // Question 7
    RadioButton question7_choice1, question7_choice2, question7_choice3, question7_choice4;
    // Question 8
    EditText question8_answer;
    // Question 9
    RadioButton question9_choice1, question9_choice2, question9_choice3, question9_choice4;
    // Question 10
    RadioButton question10_choice1, question10_choice2, question10_choice3, question10_choice4;

    int final_score = 0;
    int high_score = 0;

    private Boolean isFabOpen = false;
    private FloatingActionButton fab, fab1, fab2, fab3;
    private Animation fab_open, fab_close, rotate_forward, rotate_backward;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mad);

        // Bind FABs
        fab  = findViewById(R.id.fab);
        fab1 = findViewById(R.id.fab1);
        fab2 = findViewById(R.id.fab2);
        fab3 = findViewById(R.id.fab3);

        // Bind question views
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

        // Fix ScrollView focus so EditText fields don't steal focus on open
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

        // Load FAB animations
        fab_open         = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fab_open);
        fab_close        = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fab_close);
        rotate_forward   = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.rotate_forward);
        rotate_backward  = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.rotate_backward);

        // Toggle FAB menu open/close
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

        // fab1 — Submit quiz and calculate score
        fab1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Q1: Correct = choice2 (Snickers)
                if (question1_choice2.isChecked()) final_score++;
                // Q2: Correct = choice1 (onAttach())
                if (question2_choice1.isChecked()) final_score++;
                // Q3: Correct = choice1 AND choice2 (Horizontal + Vertical)
                if (question3_choice1.isChecked() && question3_choice2.isChecked()
                        && !question3_choice3.isChecked() && !question3_choice4.isChecked())
                    final_score++;
                // Q4: Correct = "firebase"
                if (question4_answer.getText().toString().toLowerCase().equals("firebase"))
                    final_score++;
                // Q5: Correct = choice2 (Linux)
                if (question5_choice2.isChecked()) final_score++;
                // Q6: Correct = "android debug bridge"
                if (question6_answer.getText().toString().toLowerCase().equals("android debug bridge"))
                    final_score++;
                // Q7: Correct = choice3 (Function)
                if (question7_choice3.isChecked()) final_score++;
                // Q8: Correct = "2008"
                if (question8_answer.getText().toString().toLowerCase().equals("2008"))
                    final_score++;
                // Q9: Correct = choice3 (Spinner)
                if (question9_choice3.isChecked()) final_score++;
                // Q10: Correct = choice4 (Menus)
                if (question10_choice4.isChecked()) final_score++;

                // Show popup with feedback
                LayoutInflater inflater = (LayoutInflater)
                        MadActivity.this.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
                View layout = inflater.inflate(R.layout.popup, null);

                if (final_score <= 3) {
                    ((TextView) layout.findViewById(R.id.popup)).setText(poor);
                } else if (final_score >= 4 && final_score <= 9) {
                    ((TextView) layout.findViewById(R.id.popup)).setText(doBetter);
                } else {
                    ((TextView) layout.findViewById(R.id.popup)).setText(congrats);
                }

                float density = MadActivity.this.getResources().getDisplayMetrics().density;
                final PopupWindow pw = new PopupWindow(layout, (int) density * 350, (int) density * 400, true);
                pw.setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
                pw.setTouchInterceptor(new View.OnTouchListener() {
                    public boolean onTouch(View v, MotionEvent event) {
                        if (event.getAction() == MotionEvent.ACTION_OUTSIDE) {
                            pw.dismiss();
                            return true;
                        }
                        return false;
                    }
                });
                pw.setOutsideTouchable(true);
                pw.showAtLocation(layout, Gravity.CENTER, 0, 0);

                // Show score as Toast
                Toast.makeText(getApplicationContext(), "Your Score: " + final_score, Toast.LENGTH_LONG).show();

                high_score = final_score;
                final_score = 0;

                // Auto-reset after submission
                resetAllAnswers();
            }
        });

        // fab2 — Reset all answers
        fab2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetAllAnswers();
                Toast.makeText(MadActivity.this, "Options Reset", Toast.LENGTH_SHORT).show();
            }
        });

        // fab3 — Share high score
        fab3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sharingIntent = new Intent(android.content.Intent.ACTION_SEND);
                sharingIntent.setType("text/plain");
                String shareBody = "Hey! Love Quizzes? My highscore is " + high_score + " on MAD\nCan you beat me?";
                sharingIntent.putExtra(android.content.Intent.EXTRA_TEXT, shareBody);
                startActivity(Intent.createChooser(sharingIntent, "Share via"));
            }
        });
    }

    /**
     * Clears all question selections and text inputs.
     */
    private void resetAllAnswers() {
        RadioGroup radioGroup1 = findViewById(R.id.radiogroup1);
        radioGroup1.clearCheck();
        RadioGroup radioGroup2 = findViewById(R.id.radiogroup2);
        radioGroup2.clearCheck();
        question3_choice1.setChecked(false);
        question3_choice2.setChecked(false);
        question3_choice3.setChecked(false);
        question3_choice4.setChecked(false);
        question4_answer.setText(null);
        RadioGroup radioGroup5 = findViewById(R.id.radiogroup3);
        radioGroup5.clearCheck();
        question6_answer.setText(null);
        RadioGroup radioGroup7 = findViewById(R.id.radiogroup7);
        radioGroup7.clearCheck();
        question8_answer.setText(null);
        RadioGroup radioGroup9 = findViewById(R.id.radiogroup9);
        radioGroup9.clearCheck();
        RadioGroup radioGroup10 = findViewById(R.id.radiogroup10);
        radioGroup10.clearCheck();
        final_score = 0;
    }
}
