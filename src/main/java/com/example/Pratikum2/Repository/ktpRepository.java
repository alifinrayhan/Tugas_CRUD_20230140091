

package com.example.Pratikum2.Repository;

import com.example.Pratikum2.Model.ktp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ktpRepository extends JpaRepository<ktp, Integer> {
    // Tambahkan baris ini agar ServiceImpl tidak error:
    boolean existsByNomorKtp(String nomorKtp);
    Optional<ktp> findByNomorKtp(String nomorKtp);
}