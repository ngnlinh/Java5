package com.example.demo.De1.Model;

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
@Table(name = "nhan_vien")
public class NhanVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Khong duoc de trong ma nhan vien")
    @Column(name = "ma_nhan_vien")
    private String maNhanVien;

    @NotBlank(message = "Khong duoc de trong ho ten")
    @Column(name = "ho_ten")
    private String hoTen;

    @NotNull(message = "Khong duoc de trong gioi tinh")
    @Column(name = "gioi_tinh")
    private Boolean gioiTinh;

    @NotBlank(message = "Khong duoc de trong email")
    @Column(name = "email")
    private String email;

    @NotBlank(message = "Khong duoc de trong so dien thoai")
    @Column(name = "so_dien_thoai")
    private String soDienThoai;

    @NotNull(message = "Khong duoc de trong chuc vu")
    @ManyToOne
    @JoinColumn(name = "id_chuc_vu",referencedColumnName = "id")
    private ChucVu chucVu;

}
