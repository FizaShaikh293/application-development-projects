package com.example.android.quizapplication;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class Register extends AppCompatActivity {

    EditText regEmail, regPassword, regName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
    }

    /**
     * Called when the Register button is tapped.
     * Basic validation — extend this to connect to a backend or Firebase.
     */
    public void onClickRegister(View view) {
        // TODO: Connect to Firebase Auth or a backend for real registration
        Toast.makeText(this, "Registration feature coming soon!", Toast.LENGTH_SHORT).show();
    }
}
