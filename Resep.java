package model;

public class Resep {

    private int id;
    private String nama;
    private String kategori;
    private String deskripsi;
    private String gambar;
    private int rating;

    // Constructor kosong
    public Resep() {
    }

    // Constructor isi data
    public Resep(
            int id,
            String nama,
            String kategori,
            String deskripsi,
            String gambar,
            int rating) {

        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        this.deskripsi = deskripsi;
        this.gambar = gambar;
        this.rating = rating;
    }

    // Getter dan Setter ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter dan Setter Nama
    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter dan Setter Kategori
    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // Getter dan Setter Deskripsi
    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    // Getter dan Setter Gambar
    public String getGambar() {
        return gambar;
    }

    public void setGambar(String gambar) {
        this.gambar = gambar;
    }

    // Getter dan Setter Rating
    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}