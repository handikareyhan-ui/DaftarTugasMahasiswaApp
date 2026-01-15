package com.example.daftartugasmahasiswaapp.model;

public class Tugas {

    private int id;
    private String mataKuliah;
    private String namaTugas;
    private String deadline;

    public Tugas(int id, String mataKuliah, String namaTugas, String deadline) {
        this.id = id;
        this.mataKuliah = mataKuliah;
        this.namaTugas = namaTugas;
        this.deadline = deadline;
    }

    public int getId() {
        return id;
    }

    public String getMataKuliah() {
        return mataKuliah;
    }

    public String getNamaTugas() {
        return namaTugas;
    }

    public String getDeadline() {
        return deadline;
    }
}