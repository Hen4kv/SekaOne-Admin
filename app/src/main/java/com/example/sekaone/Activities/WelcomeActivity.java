package com.example.sekaone.Activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.core.splashscreen.SplashScreen;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;

import com.example.sekaone.Helpers.StateSaver;
import com.example.sekaone.R;
import com.google.android.material.button.MaterialButton;


public class WelcomeActivity extends AppCompatActivity {

    private SplashScreen splashScreen;
    private MotionLayout motionLayout;
    private MaterialButton nextBtn;
    private StateSaver saver;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        splashScreen = SplashScreen.installSplashScreen(this);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        motionLayout = (MotionLayout) findViewById(R.id.motionLayout);
        nextBtn = (MaterialButton) findViewById(R.id.nextBtn);
        saver = new StateSaver(this, "welcome");

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                motionLayout.transitionToEnd();
            }
        },1500);

        if(saver.getState() == 1){
            Intent i = new Intent(WelcomeActivity.this, SignInUpActivity.class);
            startActivity(i);
            finish();
        }

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saver.setState(1);
                Intent i = new Intent(WelcomeActivity.this, SignInUpActivity.class);
                startActivity(i);
                finish();
            }
        });

        splashScreen.setKeepOnScreenCondition(new SplashScreen.KeepOnScreenCondition() {
            @Override
            public boolean shouldKeepOnScreen() {
                return false;
            }
        });
    }
}