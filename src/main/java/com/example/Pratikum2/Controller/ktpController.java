package com.example.Pratikum2.Controller;

import com.example.Pratikum2.Model.ktp;
import com.example.Pratikum2.Repository.ktpRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ktp")
@CrossOrigin(origins = "*")
public class ktpController {

    @Autowired
    private ktpRepository repository;

    @GetMapping
    public List<ktp> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ktp dataKtp) {
        // Debugging: Cek di console IntelliJ apakah data masuk atau null
        System.out.println("Data NIK masuk: " + dataKtp.getNomorKtp());

        if (repository.existsByNomorKtp(dataKtp.getNomorKtp())) {
            return ResponseEntity.badRequest().body("Nomor KTP sudah terdaftar!");
        }
        return ResponseEntity.ok(repository.save(dataKtp));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ktp> getById(@PathVariable Integer id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ktp> update(@PathVariable Integer id, @RequestBody ktp details) {
        return repository.findById(id).map(existingData -> {
            existingData.setNamaLengkap(details.getNamaLengkap());
            existingData.setAlamat(details.getAlamat());
            existingData.setTanggalLahir(details.getTanggalLahir());
            existingData.setJenisKelamin(details.getJenisKelamin());
            existingData.setNomorKtp(details.getNomorKtp());
            return ResponseEntity.ok(repository.save(existingData));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id) {
        repository.deleteById(id);
        return ResponseEntity.ok("Data berhasil dihapus!");
    }
}