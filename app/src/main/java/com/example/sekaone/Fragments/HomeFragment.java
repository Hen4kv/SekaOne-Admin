package com.example.sekaone.Fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sekaone.Activities.RiwayatActivity;
import com.example.sekaone.Adapter.RiwayatAdapter;
import com.example.sekaone.Adapter.beritaAdapter;
import com.example.sekaone.Adapter.produkAdapter2;
import com.example.sekaone.Model.Riwayat;
import com.example.sekaone.Model.berita;
import com.example.sekaone.Model.produk;
import com.example.sekaone.R;
import com.example.sekaone.databinding.FragmentHomeBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FirebaseStorage;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;
    private FragmentHomeBinding binding;
    public HomeFragment() {

    }

    public static HomeFragment newInstance(String param1, String param2) {
        HomeFragment fragment = new HomeFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    private RecyclerView recyclerView, recyclerView2;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();
    private List<berita> list = new ArrayList<>();
    private List<Riwayat> listRiwayat = new ArrayList<>();
    private beritaAdapter BeritaAdapter;
    private ProgressDialog progressDialog;
    private TextView pesananAktif;
    private RiwayatAdapter adapter;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
                binding = FragmentHomeBinding.inflate(inflater, container, false);
                View view = binding.getRoot();

                pesananAktif=view.findViewById(R.id.pesananAktif);
                pesananAktif.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        startActivity(new Intent(getActivity(), RiwayatActivity.class));
                    }
                });

        recyclerView2 = view.findViewById(R.id.rvMainRiwayat);

        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(requireContext()));
            adapter = new RiwayatAdapter(requireContext(), listRiwayat);
            recyclerView2.setAdapter(adapter);

            int jumlahItem = adapter.getItemCount();
            TextView jumlahItemTextView = view.findViewById(R.id.pesananAktif);
            jumlahItemTextView.setText(String.valueOf(jumlahItem));
        } else {
            // Log an error or handle the null case appropriately
            Log.e("HomeFragment", "RecyclerView is null");
        }

//        recyclerView2 = view.findViewById(R.id.rvMainRiwayat);
//        recyclerView2.setLayoutManager(new LinearLayoutManager(requireContext()));
//        adapter = new RiwayatAdapter(requireContext(), listRiwayat);
//
//        // Set adapter ke RecyclerView
//        recyclerView2.setAdapter(adapter);
//
//        // Menghitung jumlah item dari adapter
//        int jumlahItem = adapter.getItemCount();
//
//        // Menampilkan jumlah item (misalnya, dalam sebuah TextView)
//        TextView jumlahItemTextView = view.findViewById(R.id.pesananAktif);
//        jumlahItemTextView.setText(String.valueOf(jumlahItem));

        binding.btnProduk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), com.example.sekaone.Fragments.TambahProduk.class));
            }
        });

        binding.btnBerita.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getActivity(), com.example.sekaone.Fragments.TambahBerita.class));
            }
        });

        recyclerView = view.findViewById(R.id.recyclerViewBerita);
//        progressDialog = new ProgressDialog(ProfileFragment.this);
//        progressDialog.setTitle("Loading");
//        progressDialog.setMessage("Mengambil data...");

        BeritaAdapter = new beritaAdapter(getContext(), list);
        BeritaAdapter.setDialog(new beritaAdapter.Dialog() {
            @Override
            public void onClick(int pos) {
                final CharSequence[] dialogItem = {"Edit", "Hapus"};
                AlertDialog.Builder dialog = new AlertDialog.Builder(requireContext());
                dialog.setItems(dialogItem, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        switch (i){
                            case 0:
                                Intent intent = new Intent(requireContext(), TambahBerita.class);
                                intent.putExtra("id", list.get(pos).getIdBerita());
                                intent.putExtra("judul", list.get(pos).getJudul());
                                intent.putExtra("link", list.get(pos).getLink());
                                intent.putExtra("image", list.get(pos).getImage());
                                startActivity(intent);
                                break;
                            case 1:
                                deleteData(list.get(pos).getIdBerita(), list.get(pos).getImage());
                                break;
                        }
                    }
                });
                dialog.show();
            }
        });

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false);
        RecyclerView.ItemDecoration decoration = new DividerItemDecoration(getContext(), DividerItemDecoration.VERTICAL);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.addItemDecoration(decoration);
        recyclerView.setAdapter(BeritaAdapter);

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        getData();
    }

    private void getData(){
//        progressDialog.show();
        db.collection("berita")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @SuppressLint("NotifyDataSetChanged")
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        list.clear();
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                berita Berita = new berita(document.getString("judul"), document.getString("link"), document.getString("image"));
                                Berita.setIdBerita(document.getId());
                                list.add(Berita);
                            }
                            BeritaAdapter.notifyDataSetChanged();
                        }else{
                            Toast.makeText(getContext(), "Data gagal di ambil!", Toast.LENGTH_SHORT).show();
                        }
//                        progressDialog.dismiss();
                    }
                });
    }

    private void deleteData(String id, String image){
//        progressDialog.show();
        db.collection("berita").document(id)
                .delete()
                .addOnCompleteListener(new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        if (!task.isSuccessful()){
//                            progressDialog.dismiss();
                            Toast.makeText(getContext(), "Data gagal di hapus!", Toast.LENGTH_SHORT).show();
                        } else {
                            FirebaseStorage.getInstance().getReferenceFromUrl(image).delete().addOnCompleteListener(new OnCompleteListener<Void>() {
                                @Override
                                public void onComplete(@NonNull Task<Void> task) {
//                                    progressDialog.dismiss();
                                    getData();
                                }
                            });
                        }
                    }
                });
    }
}