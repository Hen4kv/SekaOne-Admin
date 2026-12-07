package com.example.sekaone.Model;

public class berita {
    private String idBerita, judul, link, image;

    public String getIdBerita() {
        return idBerita;
    }

    public void setIdBerita(String idBerita) {
        this.idBerita = idBerita;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public berita(){

    }

    public berita(String Judul, String Link, String Image){
        this.judul = Judul;
        this.link = Link;
        this.image = Image;
    }
}
