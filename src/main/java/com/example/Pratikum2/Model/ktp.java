package com.example.Pratikum2.Model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;

@Entity
@Table(name = "ktp")
public class ktp { // HAPUS @Data agar tidak bentrok

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nomorktp", unique = true, nullable = false)
    private String nomorKtp;

    private String namaLengkap;
    private String alamat;
    private LocalDate tanggalLahir;
    private String jenisKelamin;

    // --- MANUALLY ADDED GETTERS AND SETTERS ---
    // Gunakan @JsonProperty agar Spring tidak salah baca dari JSON Frontend

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    @JsonProperty("nomorKtp")
    public String getNomorKtp() { return nomorKtp; }

    @JsonProperty("nomorKtp")
    public void setNomorKtp(String nomorKtp) { this.nomorKtp = nomorKtp; }

    public String getNamaLengkap() { return namaLengkap; }
    public void setNamaLengkap(String namaLengkap) { this.namaLengkap = namaLengkap; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public LocalDate getTanggalLahir() { return tanggalLahir; }
    public void setTanggalLahir(LocalDate tanggalLahir) { this.tanggalLahir = tanggalLahir; }

    public String getJenisKelamin() { return jenisKelamin; }
    public void setJenisKelamin(String jenisKelamin) { this.jenisKelamin = jenisKelamin; }
}