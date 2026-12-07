package com.example.sekaone.Adapter;


import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sekaone.Fragments.TambahProduk;
import com.example.sekaone.Model.produkModel;
import com.example.sekaone.R;
import com.firebase.ui.firestore.FirestoreRecyclerAdapter;
import com.firebase.ui.firestore.FirestoreRecyclerOptions;

public class produkAdapter extends FirestoreRecyclerAdapter<produkModel,produkAdapter.ViewHolder>{

    /**
     * Create a new RecyclerView adapter that listens to a Firestore Query.  See {@link
     * FirestoreRecyclerOptions} for configuration options.
     *
     * @param options
     */
//    private Dialog dialog;
//    public interface Dialog {
//        void onClick(int pos);
//    }
//    public void setDialog(Dialog dialog) {
//        this.dialog = dialog;
//    }

    public produkAdapter(@NonNull FirestoreRecyclerOptions<produkModel> options, Context context) {
        super(options);
        this.mInflater = LayoutInflater.from(context);
    }
    private LayoutInflater mInflater;
    private AdapterView.OnItemClickListener mClickListener;
    public class ViewHolder extends RecyclerView.ViewHolder  {
        TextView namaBarang,hargaBarang,deskripsiBarang,stokBarang;
        Button btnEdit,btnHapus;

        ViewHolder(View itemView) {
            super(itemView);
            namaBarang = itemView.findViewById(R.id.namaBarang);
            hargaBarang = itemView.findViewById(R.id.hargaBarang);
            deskripsiBarang = itemView.findViewById(R.id.deskripsiBarang);
            stokBarang = itemView.findViewById(R.id.stokBarang );
        }
    }

    @Override
    protected void onBindViewHolder(@NonNull produkAdapter.ViewHolder holder, int position, @NonNull produkModel model) {
        holder.namaBarang.setText(model.getProduk());
        holder.hargaBarang.setText(model.getHarga());
        holder.deskripsiBarang.setText(model.getDeskripsi());
        holder.stokBarang.setText(model.getStok());
        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(getApllicationContext(), TambahProduk.class);
            }
        });

        holder.btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    deleteItem(holder.getAdapterPosition());
            }
        });
    }

    @NonNull
    @Override
    public produkAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = mInflater.inflate(R.layout.item_produk, parent, false);
        return new ViewHolder(view);
    }

    public void deleteItem(int position){
        getSnapshots().getSnapshot(position).getReference().delete();
    }
}