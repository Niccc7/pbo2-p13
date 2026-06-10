package com.pbo2.sembako.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pbo2.sembako.model.Barang;
import com.pbo2.sembako.repository.BarangRepository;

@Service
public class BarangService {

    private final BarangRepository barangRepository;

    public BarangService(BarangRepository barangRepository) {
        this.barangRepository = barangRepository;
    }

    public List<Barang> getAllBarang() {
        return barangRepository.findAll();
    }

    public Barang getBarangById(int id) { 
        return barangRepository.findById(id).orElse(null); 
    }

    public Barang getBarangByKode(String kodeBarang) {
        return barangRepository.findByKodeBarang(kodeBarang);
    }

    public void tambahBarang(Barang barang) {
        barangRepository.save(barang);
    }

    public void updateBarang(Barang barang) {
        barangRepository.save(barang);
    }

    public void hapusBarang(int id) {
        barangRepository.deleteById(id);
    }
}