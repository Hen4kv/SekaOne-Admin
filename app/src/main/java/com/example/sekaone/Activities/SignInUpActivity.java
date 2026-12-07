package com.example.sekaone.Activities;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.sekaone.R;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class SignInUpActivity extends AppCompatActivity {

    MaterialButton materialButtonReg, materialButtonLog;

    FirebaseAuth mAuth;

    @Override
    protected void onStart() {
        super.onStart();
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if(currentUser != null){
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signinup);
        mAuth = FirebaseAuth.getInstance();
        materialButtonLog = findViewById(R.id.loginBtn);
        materialButtonReg = findViewById(R.id.registerBtn);

        materialButtonReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignInUpActivity.this, Register.class);
                startActivity(intent);
            }
        });

        materialButtonLog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignInUpActivity.this, Login.class);
                startActivity(intent);
            }
        });
    }
}