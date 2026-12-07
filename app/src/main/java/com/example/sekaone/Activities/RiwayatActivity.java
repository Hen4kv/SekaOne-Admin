package com.example.sekaone.Activities;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sekaone.Adapter.RiwayatAdapter;
import com.example.sekaone.Model.Riwayat;
import com.example.sekaone.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class RiwayatActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();
    private List<Riwayat> list = new ArrayList<>();
    private FirebaseAuth fAuth;
    private RiwayatAdapter riwayatAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_riwayat);

        fAuth = FirebaseAuth.getInstance();


//        Context context = this;
//        RiwayatAdapter adapter = new RiwayatAdapter(context, list);
        recyclerView = findViewById(R.id.rvMainRiwayat);
        recyclerView.setLayoutManager(new LinearLayoutManager(getApplicationContext()));
        list = new ArrayList<>();
        riwayatAdapter = new RiwayatAdapter(getApplicationContext(), list);
        recyclerView.setAdapter(riwayatAdapter);

//        riwayatAdapter.setClickListener(new RiwayatAdapter.ClickListener() {
//            @Override
//            public void onClick(int pos) {
//                Intent intent = new Intent(RiwayatActivity.this, ProdukView.class);
//                intent.putExtra("produk", list.get(pos).getProduk());
//                intent.putExtra("nama", list.get(pos).getNama());
//                intent.putExtra("deskripsi", list.get(pos).getDeskripsi());
//                intent.putExtra("stok", list.get(pos).getStok());
//                intent.putExtra("image", list.get(pos).getImage());
//                startActivity(intent);
//            }
//        });

        db.collection("Chekout").document(fAuth.getCurrentUser().getUid())
                .collection("User")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @SuppressLint("NotifyDataSetChanged")
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        list.clear();
                        if (task.isSuccessful()){
                            for (DocumentSnapshot doc : task.getResult().getDocuments()){
                                Riwayat riwayat = doc.toObject(Riwayat.class);
                                riwayat.setIdRiwayat(doc.getId());
                                list.add(riwayat);
                                riwayatAdapter.notifyDataSetChanged();
                            }
                        }

                    }
                });
    }
}