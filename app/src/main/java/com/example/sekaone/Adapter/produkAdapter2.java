package com.example.sekaone.Adapter;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
//
//import com.trisnasejati.firestore.R;
//import com.trisnasejati.firestore.model.User;

import com.bumptech.glide.Glide;
import com.example.sekaone.R;
import com.example.sekaone.Model.produk;

import java.util.List;

public class produkAdapter2 extends RecyclerView.Adapter<produkAdapter2.MyViewHolder> {
    private Context context;
    private List<produk> list;
    private Dialog dialog;

    public interface Dialog{
        void onClick(int pos);
    }

    public void setDialog(Dialog dialog) {
        this.dialog = dialog;
    }

    public produkAdapter2(Context context, List<produk> list){
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_produk, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        holder.produk.setText(list.get(position).getProduk());
        holder.harga.setText(list.get(position).getHarga());
        holder.deskripsi.setText(list.get(position).getDeskripsi());
        holder.stok.setText(list.get(position).getStok());
        Glide.with(context).load(list.get(position).getImage()).into(holder.imageViewFire);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{
        TextView produk, harga, deskripsi, stok;
        ImageView imageViewFire;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            produk = itemView.findViewById(R.id.namaBarang);
            harga = itemView.findViewById(R.id.hargaBarang);
            deskripsi = itemView.findViewById(R.id.deskripsiBarang);
            stok = itemView.findViewById(R.id.stokBarang);
            imageViewFire = itemView.findViewById(R.id.firebaseImage);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (dialog!=null){
                        dialog.onClick(getLayoutPosition());
                    }
                }
            });
        }
    }
}