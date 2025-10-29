package com.example.demo.De2.Controller;

import com.example.demo.De2.Model.DonHang;
import com.example.demo.De2.Model.SanPham;
import com.example.demo.De2.Repository.DonHangRepository;
import com.example.demo.De2.Repository.SanPhamRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/de2")
public class DonHangController {
    @Autowired
    SanPhamRepository sanPhamRepository;

    @Autowired
    DonHangRepository donHangRepository;

    @ModelAttribute("dh")
    DonHang getDonHangs(){
        return new DonHang();
    }

    @ModelAttribute("listSanPham")
    public List<SanPham> getSanPham(){
        return sanPhamRepository.findAll();
    }

    @GetMapping("/hien-thi")
    public String hienThi(Model model){
        model.addAttribute("listDonHang",donHangRepository.findAll());
        return "de2/hienThi";
    }

    @PostMapping("/add")
    public String add(Model model, @ModelAttribute("dh")@Valid DonHang donHang, Errors errors){
        if(errors.hasErrors()){
            return "de2/hienThi";
        }
        donHangRepository.save(donHang);
        return "redirect:/de2/hien-thi";
    }

    @GetMapping("/view-update/{id}")
    public String viewUpdate(Model model, @PathVariable("id")Integer id){
        model.addAttribute("donHang",donHangRepository.findById(id).get());
        return "de2/viewUpdate";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id")Integer id){
        model.addAttribute("donHang",donHangRepository.findById(id).get());
        return "de2/detail";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("dh")@Valid DonHang donHang,Errors errors){
        if(errors.hasErrors()){
            return "de2/hienThi";
        }
        donHangRepository.save(donHang);
        return "redirect:/de2/hien-thi";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id")Integer id){
        donHangRepository.deleteById(id);
        return "redirect:/de2/hien-thi";
    }

    @GetMapping("/tim-kiem-theo-ten")
    public String timKiemTheoTen(Model model,@RequestParam(value = "tenKhachHang",required = false)String tenKhachHang){
        model.addAttribute("listDonHang",donHangRepository.findDonHangByTenKhachHangContaining(tenKhachHang));
        return "de2/hienThi";
    }

    @GetMapping("tim-kiem-theo-so-luong-dat")
    public String timKiemTheoSoLuongDat(Model model,@RequestParam("min")Integer min,@RequestParam("max")Integer max){
        List<DonHang> list = donHangRepository.findBySoLuongDatBetween(min, max);
        model.addAttribute("listDonHang",list);
        return "de2/hienThi";
    }

    @GetMapping("/sap-xep")
    public String sapXep(Model model, @RequestParam("truongSapXep")String truongSapXep, Sort sort){
        sort = Sort.by(Sort.Direction.DESC,truongSapXep);
        model.addAttribute("listDonHang",sort);
        return "de2/hienThi";
    }

    @GetMapping("/phan-trang")
    public String phanTrang(Model model,@RequestParam(value = "page",defaultValue = "0")Integer page){
        int pageSize = 5;
        Pageable pageable = PageRequest.of(page,pageSize);
        model.addAttribute("listDonHang",pageable);
        return "de2/phanTrang";
    }

}
