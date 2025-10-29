package com.example.demo.De1.Repository;

import com.example.demo.De1.Model.NhanVien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NhanVienRepository extends JpaRepository<NhanVien,Integer> {
    public List<NhanVien> findNhanVienByHoTenContaining(String hoTen);
}
