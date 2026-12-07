package com.example.sekaone.Activities;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.sekaone.R;

public class Komunitas extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_komunitas);

        LinearLayout instagramLayout = findViewById(R.id.ig);
        LinearLayout facebookLayout = findViewById(R.id.fb);
        LinearLayout whatsappLayout = findViewById(R.id.wa);

        instagramLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSocialMediaProfile("https://www.instagram.com/sekaonegresik", "com.instagram.android");
            }
        });

        facebookLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSocialMediaProfile("https://www.facebook.com/Sekaone_Gresik", "com.facebook.katana");
            }
        });

        whatsappLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSocialMediaProfile("https://wa.me/+6281234043044", "com.whatsapp");
            }
        });
    }

    private void openSocialMediaProfile(String url, String packageName) {
        Uri uri = Uri.parse(url);

        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        intent.setPackage(packageName);

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            intent.setPackage(null);
            startActivity(intent);
        }
    }
}
