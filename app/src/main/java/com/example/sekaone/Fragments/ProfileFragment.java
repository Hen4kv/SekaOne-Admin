package com.example.sekaone.Fragments;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sekaone.Adapter.produkAdapter;
import com.example.sekaone.Adapter.produkAdapter2;
import com.example.sekaone.Model.produk;
import com.example.sekaone.Model.produkModel;
import com.example.sekaone.R;
import com.example.sekaone.databinding.FragmentHomeBinding;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.example.sekaone.databinding.FragmentProfileBinding;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.google.firebase.storage.FirebaseStorage;

import java.util.ArrayList;
import java.util.List;

public class ProfileFragment extends Fragment {
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;
    private FragmentProfileBinding binding;

    public ProfileFragment() {
    }
    public static ProfileFragment newInstance(String param1, String param2) {
        ProfileFragment fragment = new ProfileFragment();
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

    private RecyclerView recyclerView;
    private FirebaseFirestore db = FirebaseFirestore.getInstance();
    private List<produk> list = new ArrayList<>();
    private produkAdapter2 ProdukAdapter2;
    private ProgressDialog progressDialog;
//    RecyclerView rvProduk;
//    produkAdapter adapter;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        View view = binding.getRoot();

//        binding.btnProduk.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                startActivity(new Intent(getActivity(), TambahProduk.class));
//            }
//        });

        recyclerView = view.findViewById(R.id.recyclerViewProduk);
//        progressDialog = new ProgressDialog(ProfileFragment.this);
//        progressDialog.setTitle("Loading");
//        progressDialog.setMessage("Mengambil data...");

        ProdukAdapter2 = new produkAdapter2(getContext(), list);
        ProdukAdapter2.setDialog(new produkAdapter2.Dialog() {
            @Override
            public void onClick(int pos) {
                final CharSequence[] dialogItem = {"Edit", "Hapus"};
                AlertDialog.Builder dialog = new AlertDialog.Builder(requireContext());
                dialog.setItems(dialogItem, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        switch (i){
                            case 0:
                                Intent intent = new Intent(requireContext(), TambahProduk.class);
                                intent.putExtra("id", list.get(pos).getId());
                                intent.putExtra("produk", list.get(pos).getProduk());
                                intent.putExtra("harga", list.get(pos).getHarga());
                                intent.putExtra("deskripsi", list.get(pos).getDeskripsi());
                                intent.putExtra("stok", list.get(pos).getStok());
                                intent.putExtra("image", list.get(pos).getImage());
                                startActivity(intent);
                                break;
                            case 1:
                                deleteData(list.get(pos).getId(), list.get(pos).getImage());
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
        recyclerView.setAdapter(ProdukAdapter2);
//        rvProduk = view.findViewById(R.id.recyclerViewProduk);
//        Query query = FirebaseFirestore.getInstance().collection("product").whereNotEqualTo("produk",null);
//        FirestoreRecyclerOptions<produkModel> options = new FirestoreRecyclerOptions.Builder<produkModel>()
//                .setQuery(query, produkModel.class)
//                .build();
//        adapter = new produkAdapter(options,getContext());
//        rvProduk.setAdapter(adapter);
//        rvProduk.setLayoutManager(new LinearLayoutManager(container.getContext(),LinearLayoutManager.VERTICAL,false));
//        adapter.startListening();
        return view;
    }

    @Override
    public void onStart() {
        super.onStart();
        getData();
    }

    private void getData(){
//        progressDialog.show();
        db.collection("product")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @SuppressLint("NotifyDataSetChanged")
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        list.clear();
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                produk Produk = new produk(document.getString("produk"), document.getString("harga"), document.getString("deskripsi"), document.getString("stok"), document.getString("image"));
                                Produk.setId(document.getId());
                                list.add(Produk);
                            }
                            ProdukAdapter2.notifyDataSetChanged();
                        }else{
                            Toast.makeText(getContext(), "Data gagal di ambil!", Toast.LENGTH_SHORT).show();
                        }
//                        progressDialog.dismiss();
                    }
                });
    }

    private void deleteData(String id, String image){
//        progressDialog.show();
        db.collection("product").document(id)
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