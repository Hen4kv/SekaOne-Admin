package com.example.sekaone.Activities;

import static androidx.constraintlayout.helper.widget.MotionEffect.TAG;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import com.example.sekaone.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

public class Register extends AppCompatActivity {
    EditText editTextEmail, editTextPass, editTextUsername, editTextConfirmPass;
    ImageButton togglePasswordVisibilityButton;
    boolean passwordVisible = false;
    MaterialButton buttonReg;
    FirebaseAuth mAuth;
    CheckBox checkBoxAgree;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        mAuth = FirebaseAuth.getInstance();
        editTextEmail = findViewById(R.id.txtEmail);
        editTextPass = findViewById(R.id.txtPass);
        editTextUsername = findViewById(R.id.txtNama);
        editTextConfirmPass = findViewById(R.id.txtKonPass);
        buttonReg = findViewById(R.id.signupBtn);
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        togglePasswordVisibilityButton = findViewById(R.id.togglePasswordVisibilityButton);

        togglePasswordVisibilityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                passwordVisible = !passwordVisible;
                if (passwordVisible) {
                    editTextPass.setTransformationMethod(null);
                    editTextConfirmPass.setTransformationMethod(null);
                    togglePasswordVisibilityButton.setImageResource(R.drawable.baseline_visibility_24);
                } else {
                    editTextPass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    editTextConfirmPass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    togglePasswordVisibilityButton.setImageResource(R.drawable.baseline_visibility_off_24);
                }
                editTextPass.setSelection(editTextPass.getText().length());
                editTextConfirmPass.setSelection(editTextConfirmPass.getText().length());
            }
        });

        checkBoxAgree = findViewById(R.id.checkboxAgree);

        checkBoxAgree.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showTermsAndConditionsDialog();
            }
        });

        buttonReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email, password, username, confirmPassword;
                email = String.valueOf(editTextEmail.getText()).trim();
                password = String.valueOf(editTextPass.getText()).trim();
                username = String.valueOf(editTextUsername.getText());
                confirmPassword = String.valueOf(editTextConfirmPass.getText());

                if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password) || TextUtils.isEmpty(username) || TextUtils.isEmpty(confirmPassword)) {
                    Toast.makeText(Register.this, "All fields are required", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (password.length() < 8 || password.length() > 16 || !isPasswordValid(password)) {
                    Toast.makeText(Register.this, "Password must be 8 to 16 characters and contain letters and numbers", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!password.equals(confirmPassword)) {
                    Toast.makeText(Register.this, "Password and Confirm Password do not match", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!checkBoxAgree.isChecked()) {
                    Toast.makeText(Register.this, "Anda harus menyetujui Persyaratan dan Ketentuan", Toast.LENGTH_SHORT).show();
                    return;
                }

                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                            @Override
                            public void onComplete(@NonNull Task<AuthResult> task) {
                                if (task.isSuccessful()) {
                                    FirebaseUser user = mAuth.getCurrentUser();

                                    user.sendEmailVerification().addOnSuccessListener(new OnSuccessListener<Void>() {
                                        @Override
                                        public void onSuccess(Void aVoid) {
                                            Toast.makeText(Register.this, "Verifikasi email terkirim.", Toast.LENGTH_SHORT).show();
                                        }
                                    }).addOnFailureListener(new OnFailureListener() {
                                        @Override
                                        public void onFailure(@NonNull Exception e) {
                                            Log.d(TAG, "onFailure: Email tidak terkirim" + e.getMessage());
                                        }
                                    });

                                    if (user != null) {
                                        String userId = user.getUid();
                                        CollectionReference usersCollection = db.collection("users");
                                        DocumentReference userDocRef = usersCollection.document(userId);

                                        Map<String, Object> userData = new HashMap<>();
                                        userData.put("username", username);
                                        userData.put("email", email);

                                        userDocRef.set(userData, SetOptions.merge())
                                                .addOnSuccessListener(new OnSuccessListener<Void>() {
                                                    @Override
                                                    public void onSuccess(Void aVoid) {
                                                        Toast.makeText(Register.this, "Account created.", Toast.LENGTH_SHORT).show();
//                                                        finish();
                                                    }
                                                })
                                                .addOnFailureListener(new OnFailureListener() {
                                                    @Override
                                                    public void onFailure(@NonNull Exception e) {
                                                        Toast.makeText(Register.this, "Failed to create account."+ task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                                                    }
                                                });
                                        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                                        startActivity(intent);
                                    }
                                } else {
                                    Toast.makeText(Register.this, "Authentication failed.",
                                            Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
            }
        });
    }

    private boolean isPasswordValid(String password) {
        String pattern = "^(?=.*[A-Za-z])(?=.*\\d).+$";
        return password.matches(pattern);
    }

    private void showTermsAndConditionsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Persyaratan dan Ketentuan Aplikasi SEKAONE APP");
        builder.setMessage("Selamat datang di Aplikasi SEKAONE. Sebelum Anda dapat menggunakan aplikasi ini, Anda harus menyetujui dan mematuhi persyaratan dan ketentuan berikut ini:" +
                "1. Deskripsi Aplikasi\n" +
                "Aplikasi Sekaone adalah platform untuk pembelian barang yang ada di toko kami \n" +
                "2. Persetujuan Pengguna\n" +
                "Dengan mendaftar dan menggunakan aplikasi kami, Anda menyetujui sepenuhnya persyaratan dan ketentuan ini.\n" +
                "3. Syarat Penggunaan\n" +
                "Anda setuju untuk tidak menggunakan aplikasi ini untuk tujuan ilegal atau melanggar hak-hak orang lain.\n" +
                "4. Privasi dan Data Pengguna\n" +
                "Kami akan mengumpulkan dan mengelola data pengguna sesuai dengan Kebijakan Privasi kami yang terpisah.\n" +
                "5. Kewajiban Pengguna\n" +
                "Anda bertanggung jawab penuh atas aktivitas yang terkait dengan akun Anda dan harus menjaga keamanannya.\n" +
                "6. Kebijakan Pembayaran\n" +
                "Untuk layanan berbayar, Anda setuju untuk membayar biaya yang sesuai. Detail pembayaran akan dijelaskan dalam layanan yang bersangkutan.\n" +
                "7. Ketentuan Pembatalan\n" +
                "Jika Anda ingin membatalkan akun Anda, Anda dapat melakukannya dengan mengikuti prosedur pembatalan yang tercantum dalam aplikasi.");

        // Tombol "Tutup" untuk menutup dialog
        builder.setPositiveButton("Tutup", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        builder.create().show();
    }
}