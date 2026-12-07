package com.example.sekaone.Activities;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.sekaone.Fragments.SettingsFragment;
import com.example.sekaone.R;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.squareup.picasso.Picasso;

import java.util.HashMap;
import java.util.Map;

public class profileAkun extends AppCompatActivity {
    EditText profileFullName,profileEmail,profilePhone,profileJekel,profileBirth;
    ImageView profileImageView;
    Button saveBtn;
    FirebaseAuth fAuth;
    FirebaseFirestore fStore;
    FirebaseUser user;
    StorageReference storageReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_akun);

//        Intent data = getIntent();
//        final String fullName = data.getStringExtra("username");
//        String email = data.getStringExtra("email");
//
//        fAuth = FirebaseAuth.getInstance();
//        fStore = FirebaseFirestore.getInstance();
//        user = fAuth.getCurrentUser();
//        storageReference = FirebaseStorage.getInstance().getReference();
//
//        profileFullName = findViewById(R.id.editTextUsername);
//        profileEmail = findViewById(R.id.editTextEmail);
//        profilePhone = findViewById(R.id.editTextTelpon);
//        profileJekel = findViewById(R.id.editTextJekel);
//        profileBirth = findViewById(R.id.editTextBirth);
//        profileImageView = findViewById(R.id.profilView);
//        saveBtn = findViewById(R.id.updateAkun);
//
//        StorageReference profileRef = storageReference.child("users/"+fAuth.getCurrentUser().getUid()+"/profile.jpg");
//        profileRef.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
//            @Override
//            public void onSuccess(Uri uri) {
//                Picasso.get().load(uri).into(profileImageView);
//            }
//        });
//
//        profileImageView.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent openGalleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
//                startActivityForResult(openGalleryIntent,1000);
//            }
//        });

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                if(profileFullName.getText().toString().isEmpty() || profileEmail.getText().toString().isEmpty() || profilePhone.getText().toString().isEmpty()
//                        || profileJekel.getText().toString().isEmpty() || profileBirth.getText().toString().isEmpty()){
//                    Toast.makeText(profileAkun.this, "One or Many fields are empty.", Toast.LENGTH_SHORT).show();
//                    return;
//                }
//
//                final String email = profileEmail.getText().toString();
//                user.updateEmail(email).addOnSuccessListener(new OnSuccessListener<Void>() {
//                    @Override
//                    public void onSuccess(Void aVoid) {
//                        DocumentReference docRef = fStore.collection("users").document(user.getUid());
//                        Map<String,Object> edited = new HashMap<>();
//                        edited.put("email",email);
//                        edited.put("username",profileFullName.getText().toString());
//                        edited.put("phone",profilePhone.getText().toString());
//                        edited.put("jekel",profileJekel.getText().toString());
//                        edited.put("lahir",profileBirth.getText().toString());
//
//                        docRef.update(edited).addOnSuccessListener(new OnSuccessListener<Void>() {
//                            @Override
//                            public void onSuccess(Void aVoid) {
//                                Toast.makeText(profileAkun.this, "Profile Updated", Toast.LENGTH_SHORT).show();
//                                FragmentManager fragmentManager = getSupportFragmentManager();
//                                FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
//
//                                SettingsFragment settingsFragment = new SettingsFragment();
//                                fragmentTransaction.replace(R.id.fragment_setting, settingsFragment);
//                                fragmentTransaction.commit();
//                            }
//                        });
//                        Toast.makeText(profileAkun.this, "Email is changed.", Toast.LENGTH_SHORT).show();
//                    }
//                }).addOnFailureListener(new OnFailureListener() {
//                    @Override
//                    public void onFailure(@NonNull Exception e) {
//                        Toast.makeText(profileAkun.this,   e.getMessage(), Toast.LENGTH_SHORT).show();
//                    }
//                });
//
//                profileEmail.setText(email);
//                profileFullName.setText(fullName);
//
//                Log.d(TAG, "onCreate: " + fullName + " " + email + " ");
//                Toast.makeText(profileAkun.this, "Perubahan Tersimpan", Toast.LENGTH_SHORT).show();
//
//                Intent intent = new Intent(profileAkun.this, MainActivity.class);
//                intent.putExtra("fragmentToLoad", MainActivity.MODE_APPEND);
//                startActivity(intent);
//                finish();
            }
        });

    }
}