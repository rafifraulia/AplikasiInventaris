package com.example.aplikasiinventaris;
public class Barang {
    private int id;
    private String nama;
    private int jumlah;
    private double harga;
    private String lokasi;

    public Barang(int id, String nama, int jumlah, double harga, String lokasi) {
        this.id = id; this.nama = nama; this.jumlah = jumlah; this.harga = harga; this.lokasi = lokasi;
    }

    public Barang(String nama, int jumlah, double harga, String lokasi) {
        this(-1, nama, jumlah, harga, lokasi);
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public int getJumlah() { return jumlah; }
    public double getHarga() { return harga; }
    public String getLokasi() { return lokasi; }

    public void setId(int id) { this.id = id; }
    public void setNama(String nama) { this.nama = nama; }
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }
    public void setHarga(double harga) { this.harga = harga; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }
}
