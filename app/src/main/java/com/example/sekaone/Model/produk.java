package com.example.sekaone.Model;

public class produk {
    private String id, produk, harga, deskripsi, stok, image;

    public produk(){

    }

    public produk(String Produk, String Harga, String Deskripsi, String Stok, String Image){
        this.produk = Produk;
        this.harga = Harga;
        this.deskripsi = Deskripsi;
        this.stok = Stok;
        this.image = Image;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProduk() {
        return produk;
    }

    public void setProduk(String produk) {
        this.produk = produk;
    }

    public String getHarga() {
        return harga;
    }

    public void setHarga(String harga) {
        this.harga = harga;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getStok() {
        return stok;
    }

    public void setStok(String stok) {
        this.stok = stok;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
