package com.example.demo.De2.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "don_hang")
public class DonHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Không được để trống tên khách hàng")
    @Column(name = "ten_khach_hang")
    private String tenKhachHang;

    @NotNull(message = "Không được để trống số lượng đặt")
    @Column(name = "so_luong_dat")
    private Integer soLuongDat;

    @NotNull(message = "Không được để trống trạng thái")
    @Column(name = "trang_thai")
    private Boolean trangThai;

    @NotNull(message = "Không được để trống sản phẩm")
    @ManyToOne
    @JoinColumn(name = "id_san_pham",referencedColumnName = "id")
    private SanPham sanPham;
}
