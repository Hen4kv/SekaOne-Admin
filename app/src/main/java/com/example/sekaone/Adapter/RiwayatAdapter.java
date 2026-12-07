package com.example.sekaone.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.sekaone.Activities.RiwayatViewActivity;
import com.example.sekaone.Model.Riwayat;
import com.example.sekaone.R;

import java.util.List;

public class RiwayatAdapter extends RecyclerView.Adapter<RiwayatAdapter.MyViewHolder> {
    private Context context;
    private List<Riwayat> list;
    private ClickListener clickListener;
    public interface ClickListener {
        void onClick(int position);
    }
    public void setClickListener(ClickListener listener) {
        this.clickListener = listener;
    }

    public RiwayatAdapter(Context context, List<Riwayat> list){
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_riwayat, parent, false);
        return new MyViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
//        String produk,nama, telpon,useradres,city,price,quantity,ongkir,totalAmount,currentDate,currentTime;

        holder.produk.setText(list.get(position).getProduk());
        holder.status.setText(list.get(position).getStatus());
        final String produk = list.get(position).getProduk();
        final String status = list.get(position).getStatus();
        final String nama = list.get(position).getNama();
        final String telpon = list.get(position).getTelpon();
        final String useradres = list.get(position).getUseradres()+list.get(position).getCity();
        final String city = list.get(position).getCity();
        final String price = list.get(position).getPrice();
        final String quantity = list.get(position).getQuantity();
        final String ongkir = list.get(position).getOngkir();
        final String service = list.get(position).getService();
        final String etd = list.get(position).getEtd();
        final String totalAmount = list.get(position).getTotalAmount();
        final String currentDate = list.get(position).getCurrentTime()+list.get(position).getCurrentDate();
        final String confirmDate = list.get(position).getConfirmTime()+list.get(position).getConfirmDate();
        final String kirimDate = list.get(position).getKirimTime()+list.get(position).getKirimDate();
        final String terimaDate = list.get(position).getTerimaTime()+list.get(position).getTerimaDate();
        final String resi = list.get(position).getResi();
        final String id = list.get(position).getIdRiwayat();

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, RiwayatViewActivity.class);
                intent.putExtra("id", id);
                intent.putExtra("produk", produk);
                intent.putExtra("status", status);
                intent.putExtra("nama", nama);
                intent.putExtra("telpon", telpon);
                intent.putExtra("useradres"+" "+"city", useradres);
                intent.putExtra("city", city);
                intent.putExtra("price", price);
                intent.putExtra("quantity", quantity);
                intent.putExtra("ongkir", ongkir);
                intent.putExtra("service", service);
                intent.putExtra("etd", etd);
                intent.putExtra("totalAmount", totalAmount);
                intent.putExtra("currentTime"+" "+"currentDate", currentDate);
                intent.putExtra("confirmTime"+" "+"confirmDate", confirmDate);
                intent.putExtra("kirimTime"+" "+"kirimDate", kirimDate);
                intent.putExtra("terimaTime"+" "+"terimaDate", terimaDate);
                intent.putExtra("resi", resi);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder{
        TextView produk, status;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            produk = itemView.findViewById(R.id.namaProduk);
            status = itemView.findViewById(R.id.tvStatus);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (clickListener!=null){
                        clickListener.onClick(getLayoutPosition());
                    }
                }
            });
        }
    }
}