package com.example.android.quizapplication;

import android.content.Intent;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class Login extends AppCompatActivity {

    EditText email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = (EditText) findViewById(R.id.email);
        password = (EditText) findViewById(R.id.password);
    }

    /**
     * Called when the Submit button is tapped.
     * Validates email and password, then navigates to PlayActivity on success.
     */
    public void onClickSubmit(View view) {
        String Email = email.getText().toString();
        final String pass = password.getText().toString();

        if (TextUtils.isEmpty(Email)) {
            Toast.makeText(getApplicationContext(), "Enter email address!", Toast.LENGTH_SHORT).show();
            return;
        } else if (TextUtils.isEmpty(pass)) {
            Toast.makeText(getApplicationContext(), "Enter password!", Toast.LENGTH_SHORT).show();
            return;
        } else if (password.length() < 6) {
            password.setError("Should be greater than 6");
        } else {
            Toast.makeText(this, "User logged in successfully", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(Login.this, PlayActivity.class);
            startActivity(intent);
            finish();
        }
    }
}
