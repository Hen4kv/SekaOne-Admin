package com.example.sekaone.Activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.sekaone.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;

public class RiwayatViewActivity extends AppCompatActivity {
    TextView produk, jumlah, total, alamat,tglpesan,harga, nama,telpon,service,cost,etd, status, tglKonfirm, tglKirim;
    MaterialButton konfirmasi, kirim;
    EditText inputResi;
    private String id = "";
    private FirebaseFirestore firestore;
    private FirebaseAuth fAuth;
    String statuss;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat_view);

        produk=findViewById(R.id.namaRiwayat);
        jumlah=findViewById(R.id.tvJumlah);
        total=findViewById(R.id.tvTotal);
        alamat=findViewById(R.id.tvAlamat);
        tglpesan=findViewById(R.id.tvTgl);
        harga=findViewById(R.id.tvHarga);
        nama=findViewById(R.id.tvnama);
        telpon=findViewById(R.id.tvTelpon);
        service=findViewById(R.id.tvService);
        cost=findViewById(R.id.tvCost);
        etd=findViewById(R.id.tvEtd);
        status=findViewById(R.id.tvStatus);
        tglKonfirm=findViewById(R.id.tvTglConfirm);
        tglKirim=findViewById(R.id.tvTglkirim);

        inputResi=findViewById(R.id.ad_resi);
        konfirmasi=findViewById(R.id.btnConfirm);
        kirim=findViewById(R.id.btnKirim);

        firestore = FirebaseFirestore.getInstance();
        fAuth = FirebaseAuth.getInstance();

        String confirmTime, confirmDate;
        Calendar calForDate;
        calForDate = Calendar.getInstance();
        SimpleDateFormat currentDate = new SimpleDateFormat("dd MM yyyy");
        confirmDate = currentDate.format(calForDate.getTime());
        SimpleDateFormat currentTime = new SimpleDateFormat("HH:mm:ss a");
        confirmTime = currentTime.format(calForDate.getTime());

        konfirmasi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Assume you have the DocumentReference for the document you want to update
                DocumentReference docRef = firestore.collection("Chekout")
                        .document(fAuth.getCurrentUser().getUid())
                        .collection("User")
                        .document(id); // Replace "your_document_id" with the actual document ID you want to update

                // Create a map with the fields you want to update
                HashMap<String, Object> updates = new HashMap<>();
                updates.put("status", "dikonfirmasi");
                updates.put("confirmTime", confirmTime);
                updates.put("confirmDate", confirmDate);

                // Update the document
                docRef.update(updates)
                        .addOnSuccessListener(new OnSuccessListener<Void>() {
                            @Override
                            public void onSuccess(Void aVoid) {
                                // Document updated successfully
                                Toast.makeText(RiwayatViewActivity.this, "Status updated successfully", Toast.LENGTH_SHORT).show();
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                // Failed to update document
                                Toast.makeText(RiwayatViewActivity.this, "Failed to update status", Toast.LENGTH_SHORT).show();
                            }
                        });

            }
        });

//        if (statuss!=null &&  statuss.equals("dikirim")) {
//            // Jika nilai TextView sesuai kondisi tertentu
//            Log.d("TAG", "Condition is true");
//            kirim.setEnabled(false); // Menonaktifkan tombol
//        } else {
//            // Jika nilai TextView tidak sesuai kondisi tertentu
//            kirim.setEnabled(true); // Mengaktifkan tombol
//        }

        String kirimTime, kirimDate;
        Calendar calForDate2;
        calForDate2 = Calendar.getInstance();
        SimpleDateFormat KirimDate = new SimpleDateFormat("dd MM yyyy");
        kirimDate = KirimDate.format(calForDate2.getTime());
        SimpleDateFormat KirimTime = new SimpleDateFormat("HH:mm:ss a");
        kirimTime = KirimTime.format(calForDate2.getTime());

        kirim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String resi = inputResi.getText().toString();
                if (!resi.isEmpty()){
                    DocumentReference docRef = firestore.collection("Chekout")
                            .document(fAuth.getCurrentUser().getUid())
                            .collection("User")
                            .document(id); // Replace "your_document_id" with the actual document ID you want to update

                    // Create a map with the fields you want to update
                    HashMap<String, Object> updates = new HashMap<>();
                    updates.put("resi", resi);
                    updates.put("status", "dikirim");
                    updates.put("kirimDate", kirimDate);
                    updates.put("kirimTime", kirimTime);

                    // Update the document
                    docRef.update(updates)
                            .addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void aVoid) {
                                    // Document updated successfully
                                    Toast.makeText(RiwayatViewActivity.this, "Status kirim successfully", Toast.LENGTH_SHORT).show();
                                    startActivity(new Intent(RiwayatViewActivity.this, RiwayatActivity.class));
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(@NonNull Exception e) {
                                    // Failed to update document
                                    Toast.makeText(RiwayatViewActivity.this, "Failed to kirim", Toast.LENGTH_SHORT).show();
                                }
                            });
                } else {
                    Toast.makeText(RiwayatViewActivity.this, "Isi data Resi", Toast.LENGTH_SHORT).show();
                }
            }
        });

        Intent intent = getIntent();
        if (intent!=null){
            id = intent.getStringExtra("id");
            produk.setText(intent.getStringExtra("produk"));
            jumlah.setText(intent.getStringExtra("quantity"));
            total.setText("Rp. "+intent.getStringExtra("totalAmount"));
            alamat.setText(intent.getStringExtra("useradres"+" "+"city"));
            tglpesan.setText(intent.getStringExtra("currentTime"+" "+"currentDate"));
            harga.setText("Rp. "+intent.getStringExtra("price"));
            nama.setText(intent.getStringExtra("nama"));
            telpon.setText(intent.getStringExtra("telpon"));
            service.setText(intent.getStringExtra("service"));
            etd.setText(intent.getStringExtra("etd"));
            cost.setText(intent.getStringExtra("ongkir"));
            status.setText(intent.getStringExtra("status"));
            statuss=intent.getStringExtra("status");
            tglKonfirm.setText(intent.getStringExtra("confirmTime"+" "+"confirmDate"));
            tglKirim.setText(intent.getStringExtra("kirimTime"+" "+"kirimDate"));
            inputResi.setText(intent.getStringExtra("resi"));
        }
    }
}