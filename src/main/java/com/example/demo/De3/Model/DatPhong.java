package com.example.demo.De3.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "dat_phong")
@Entity
public class DatPhong {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Khong duoc de trong")
    @Column(name = "ten_khach_hang")
    private String tenKhachHang;

    @NotNull(message = "Khong duoc de trong")
    @Min(value = 1, message = "Số đêm đặt phải lớn hơn 0")
    @Column(name = "so_dem_dat")
    private Integer soDemDat;

    @NotNull(message = "Khong duoc de trong")
    @Column(name = "trang_thai")
    private Boolean trangThai;

    @NotNull(message = "Khong duoc de trong")
    @ManyToOne
    @JoinColumn(name = "id_phong",referencedColumnName = "id")
    private Phong phong;
}
