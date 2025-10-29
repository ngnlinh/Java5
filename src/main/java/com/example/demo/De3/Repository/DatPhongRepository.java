package com.example.demo.De3.Repository;

import com.example.demo.De3.Model.DatPhong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DatPhongRepository extends JpaRepository<DatPhong,Integer> {
    public List<DatPhong> findDatPhongByTenKhachHangContaining(String tenKhachHang);

    // 🔹 Tìm theo khoảng số đêm đặt
    @Query("SELECT d FROM DatPhong d WHERE d.soDemDat BETWEEN :min AND :max")
    List<DatPhong> findBySoDemDatBetween(@Param("min") Integer min, @Param("max") Integer max);

    // 🔹 Tìm theo tên phòng
    @Query("SELECT d FROM DatPhong d WHERE d.phong.tenPhong = :tenPhong")
    List<DatPhong> findByTenPhong(@Param("tenPhong") String tenPhong);

}
