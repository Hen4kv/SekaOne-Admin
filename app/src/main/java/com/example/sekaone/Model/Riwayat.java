package com.example.sekaone.Model;

public class Riwayat {
    private String idRiwayat,status, nama, telpon,useradres,city,produk,price,quantity,ongkir,service,etd,totalAmount,currentDate,currentTime,confirmDate,confirmTime,kirimDate,kirimTime,terimaDate,terimaTime,resi;

    public Riwayat(){

    }

    public Riwayat(String resi,String status, String nama, String telpon, String useradres, String city, String produk, String price, String quantity, String ongkir, String service, String etd, String totalAmount, String currentDate, String currentTime, String confirmDate, String confirmTime, String kirimDate, String kirimTime, String terimaDate, String terimaTime) {
        this.resi = resi;
        this.status = status;
        this.nama = nama;
        this.telpon = telpon;
        this.useradres = useradres;
        this.city = city;
        this.produk = produk;
        this.price = price;
        this.quantity = quantity;
        this.ongkir = ongkir;
        this.service = service;
        this.etd = etd;
        this.totalAmount = totalAmount;
        this.currentDate = currentDate;
        this.currentTime = currentTime;
        this.confirmDate = confirmDate;
        this.confirmTime = confirmTime;
        this.kirimDate = kirimDate;
        this.kirimTime = kirimTime;
        this.terimaDate = terimaDate;
        this.terimaTime = terimaTime;
    }

    public String getIdRiwayat() {
        return idRiwayat;
    }

    public void setIdRiwayat(String idRiwayat) {
        this.idRiwayat = idRiwayat;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getTelpon() {
        return telpon;
    }

    public void setTelpon(String telpon) {
        this.telpon = telpon;
    }

    public String getUseradres() {
        return useradres;
    }

    public void setUseradres(String useradres) {
        this.useradres = useradres;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getProduk() {
        return produk;
    }

    public void setProduk(String produk) {
        this.produk = produk;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getOngkir() {
        return ongkir;
    }

    public void setOngkir(String ongkir) {
        this.ongkir = ongkir;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getEtd() {
        return etd;
    }

    public void setEtd(String etd) {
        this.etd = etd;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getCurrentDate() {
        return currentDate;
    }

    public void setCurrentDate(String currentDate) {
        this.currentDate = currentDate;
    }

    public String getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(String currentTime) {
        this.currentTime = currentTime;
    }

    public String getConfirmDate() {
        return confirmDate;
    }

    public void setConfirmDate(String confirmDate) {
        this.confirmDate = confirmDate;
    }

    public String getConfirmTime() {
        return confirmTime;
    }

    public void setConfirmTime(String confirmTime) {
        this.confirmTime = confirmTime;
    }

    public String getKirimDate() {
        return kirimDate;
    }

    public void setKirimDate(String kirimDate) {
        this.kirimDate = kirimDate;
    }

    public String getKirimTime() {
        return kirimTime;
    }

    public void setKirimTime(String kirimTime) {
        this.kirimTime = kirimTime;
    }

    public String getTerimaDate() {
        return terimaDate;
    }

    public void setTerimaDate(String terimaDate) {
        this.terimaDate = terimaDate;
    }

    public String getTerimaTime() {
        return terimaTime;
    }

    public void setTerimaTime(String terimaTime) {
        this.terimaTime = terimaTime;
    }

    public String getResi() {
        return resi;
    }

    public void setResi(String resi) {
        this.resi = resi;
    }
}
