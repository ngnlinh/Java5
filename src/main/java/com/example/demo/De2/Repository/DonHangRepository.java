package com.example.demo.De2.Repository;

import com.example.demo.De2.Model.DonHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonHangRepository extends JpaRepository<DonHang,Integer> {
     List<DonHang> findBySoLuongDatBetween(Integer min,Integer max);

     List<DonHang> findDonHangByTenKhachHangContaining(String tenKhachHang);
}
