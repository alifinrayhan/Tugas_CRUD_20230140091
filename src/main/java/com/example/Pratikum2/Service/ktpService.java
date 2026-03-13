package com.example.Pratikum2.Service;

import com.example.Pratikum2.Model.ktp;

import java.util.List;

public interface ktpService {
    ktp create(ktp ktp);
    List<ktp> getAll();
    ktp getById(Integer id);

    ktp update(Integer id, ktp ktp);

    void delete(Integer id);
}