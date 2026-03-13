package com.example.Pratikum2.Service.impl;

import com.example.Pratikum2.Model.ktp;
import com.example.Pratikum2.Repository.ktpRepository;
import com.example.Pratikum2.Service.ktpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ktpServiceImpl implements ktpService {

    @Autowired
    private ktpRepository ktpRepository;

    @Override
    public ktp create(ktp dataKtp) {
        // Pengecekan NIK Duplikat
        if (ktpRepository.existsByNomorKtp(dataKtp.getNomorKtp())) {
            throw new RuntimeException("Gagal: Nomor KTP " + dataKtp.getNomorKtp() + " sudah terdaftar!");
        }
        return ktpRepository.save(dataKtp);
    }

    @Override
    public List<ktp> getAll() {
        return ktpRepository.findAll();
    }

    @Override
    public ktp getById(Integer id) {
        return ktpRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Data KTP dengan ID " + id + " tidak ditemukan."));
    }

    @Override
    public ktp update(Integer id, ktp ktpDetails) {
        // Ambil data lama
        ktp existingKtp = getById(id);

        // Update field-nya
        existingKtp.setNamaLengkap(ktpDetails.getNamaLengkap());
        existingKtp.setAlamat(ktpDetails.getAlamat());
        existingKtp.setTanggalLahir(ktpDetails.getTanggalLahir());
        existingKtp.setJenisKelamin(ktpDetails.getJenisKelamin());

        // Update NIK juga jika perlu (biasanya NIK tidak berubah, tapi buat jaga-jaga)
        existingKtp.setNomorKtp(ktpDetails.getNomorKtp());

        return ktpRepository.save(existingKtp);
    }

    @Override
    public void delete(Integer id) {
        // Pastikan data ada sebelum dihapus
        if (!ktpRepository.existsById(id)) {
            throw new RuntimeException("Gagal menghapus: ID " + id + " tidak ditemukan.");
        }
        ktpRepository.deleteById(id);
    }
}