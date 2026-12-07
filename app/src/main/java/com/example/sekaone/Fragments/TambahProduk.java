package com.example.sekaone.Fragments;

import static com.google.firebase.appcheck.internal.util.Logger.TAG;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.sekaone.R;
import com.example.sekaone.databinding.TambahProdukBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;


public class TambahProduk extends AppCompatActivity {
    int PICK_IMAGE_REQUEST = 0 ;
    private Uri imageUri;
    private ProgressDialog progressDialog;
    private ImageView imageViewFire;
    private TambahProdukBinding binding;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();
    private EditText editProduk, editHarga, editDeskripsi, editStok;
    private String id = "";


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = TambahProdukBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        editProduk = findViewById(R.id.namaProduk);
        editHarga = findViewById(R.id.Harga);
        editDeskripsi = findViewById(R.id.deskripsiProduk);
        editStok = findViewById(R.id.jumlahStok);
        imageViewFire = findViewById(R.id.firebaseImage);

        imageViewFire.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                selectImage();
            }
        });

        progressDialog = new ProgressDialog(TambahProduk.this);
        progressDialog.setTitle("Loading");
        progressDialog.setMessage("Menyimpan...");

        binding.tambahproduk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(editProduk.getText().length()>0 && editHarga.getText().length()>0 &&
                        editDeskripsi.getText().length()>0 && editStok.getText().length()>0){
                    saveImageToFirebase(editProduk.getText().toString(), editHarga.getText().toString(),
                            editDeskripsi.getText().toString(), editStok.getText().toString());
                } else {
                    Toast.makeText(getApplicationContext(), "Silahkan isi semua data", Toast.LENGTH_SHORT).show();
                }
            }
        });

        Intent intent = getIntent();
        if (intent!=null){
            id = intent.getStringExtra("id");
            editProduk.setText(intent.getStringExtra("produk"));
            editHarga.setText(intent.getStringExtra("harga"));
            editDeskripsi.setText(intent.getStringExtra("deskripsi"));
            editStok.setText(intent.getStringExtra("stok"));
            Glide.with(getApplicationContext()).load(intent.getStringExtra("image")).into(imageViewFire);
        }
    }

//    private void uploadImage() {
//        progressDialog = new ProgressDialog(this);
//        progressDialog.setTitle("Uploading File...");
//        progressDialog.show();
//
//        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.CANADA);
//        Date now = new Date();
//        String fileName = dateFormat.format(now);
//        storageReference = FirebaseStorage.getInstance().getReference("imageProduk/"+fileName);
//
//        storageReference.putFile(imageUri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
//            @Override
//            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
//                binding.firebaseImage.setImageURI(null);
//                Toast.makeText(TambahProduk.this,"Sukses Tambah Gambar", Toast.LENGTH_SHORT).show();
//                if(progressDialog.isShowing())
//                    progressDialog.dismiss();
//            }
//        }).addOnFailureListener(new OnFailureListener() {
//            @Override
//            public void onFailure(@NonNull Exception e) {
//                if(progressDialog.isShowing())
//                    progressDialog.dismiss();
//                Toast.makeText(TambahProduk.this,"Gagal Tambah Gambar", Toast.LENGTH_SHORT).show();
//            }
//        });
//    }

    private void saveData(String produk, String harga, String deskripsi, String stok, String image){
        Map<String, Object> user = new HashMap<>();
        user.put("produk", produk);
        user.put("harga", harga);
        user.put("deskripsi", deskripsi);
        user.put("stok", stok);
        user.put("image", image);

        progressDialog.show();
        if (id!=null){
            db.collection("product").document(id)
                    .set(user)
                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()){
                                Toast.makeText(getApplicationContext(), "Berhasil!", Toast.LENGTH_SHORT).show();
                                finish();
                            }else{
                                Toast.makeText(getApplicationContext(), "Gagal!", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
        }else {
            db.collection("product")
                    .add(user)
                    .addOnSuccessListener(new OnSuccessListener<DocumentReference>() {
                        @Override
                        public void onSuccess(DocumentReference documentReference) {
                            Toast.makeText(getApplicationContext(), "Berhasil!", Toast.LENGTH_SHORT).show();
                            progressDialog.dismiss();
                            finish();
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            Toast.makeText(getApplicationContext(), e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                            progressDialog.dismiss();
                        }
                    });
        }
    }

    private void selectImage() {
        final CharSequence[] items = {"Ambil Foto", "Pilih dari Galeri", "Cancel"};
        AlertDialog.Builder builder = new AlertDialog.Builder(TambahProduk.this);
        builder.setTitle (getString (R.string.app_name));
        builder.setIcon (R.mipmap.ic_launcher);
        builder.setItems (items, (dialog, item) -> {
            if (items [item].equals("Ambil Foto")) {
                Intent intent = new Intent (MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, 10);
            } else if (items [item].equals("Pilih dari Galeri")) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(Intent.createChooser (intent,"Select Image"),20);
            } else if (items [item].equals("Cancel")) {
                dialog.dismiss();
            }
        });
        builder.show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 20 && resultCode == RESULT_OK && data != null) {
            final Uri path = data.getData();
            Thread thread = new Thread() {
                @Override
                public void run() {
                    try {
                        InputStream inputStream = getContentResolver().openInputStream(path);
                        Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                        runOnUiThread(() -> {
                            imageViewFire.setImageBitmap(bitmap);
                        });
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            };
            thread.start();
        }

        if (requestCode == 10 && resultCode == RESULT_OK) {
            final Bundle extras = data.getExtras();
            Thread thread = new Thread() {
                @Override
                public void run() {
                    Bitmap bitmap = (Bitmap) extras.get("data");
                    runOnUiThread(() -> {
                        imageViewFire.setImageBitmap(bitmap);
                    });
                }
            };
            thread.start();
        }
    }

    private void saveImageToFirebase(String produk, String harga, String deskripsi, String stok) {
        progressDialog.show();
        imageViewFire.setDrawingCacheEnabled(true);
        imageViewFire.buildDrawingCache();
        Bitmap bitmap = ((BitmapDrawable) imageViewFire.getDrawable()).getBitmap();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        byte[] data = baos.toByteArray();

        FirebaseStorage storage = FirebaseStorage.getInstance();
        StorageReference reference = storage.getReference("images").child("IMG"+new Date().getTime()+".jpeg");

        UploadTask uploadTask = reference.putBytes(data);
        uploadTask.addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(getApplicationContext(), e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                progressDialog.dismiss();
            }
        }).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                if(taskSnapshot.getMetadata()!=null){
                    if(taskSnapshot.getMetadata().getReference()!=null){
                        taskSnapshot.getMetadata().getReference().getDownloadUrl().addOnCompleteListener(new OnCompleteListener<Uri>() {
                            @Override
                            public void onComplete(@NonNull Task<Uri> task) {
                                if(task.getResult()!=null) {
                                    saveData(produk, harga, deskripsi, stok, task.getResult().toString());
                                } else {
                                    progressDialog.dismiss();
                                    Toast.makeText(getApplicationContext(), "Gagal!", Toast.LENGTH_SHORT).show();
                                }
                            }
                        });
                    } else {
                        progressDialog.dismiss();
                        Toast.makeText(getApplicationContext(), "Gagal!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    progressDialog.dismiss();
                    Toast.makeText(getApplicationContext(), "Gagal!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
