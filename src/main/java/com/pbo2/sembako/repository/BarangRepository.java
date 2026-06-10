package com.pbo2.sembako.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.pbo2.sembako.model.Barang;

@Repository
public interface BarangRepository extends JpaRepository<Barang, Integer> {
    Barang findByKodeBarang(String kodeBarang);
}