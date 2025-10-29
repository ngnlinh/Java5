package com.example.demo.De1.Controller;

import com.example.demo.De1.Model.ChucVu;
import com.example.demo.De1.Model.NhanVien;
import com.example.demo.De1.Repository.ChucVuRepository;
import com.example.demo.De1.Repository.NhanVienRepository;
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
@RequestMapping("/de1")
public class NhanVienController {
    @Autowired
    NhanVienRepository nhanVienRepository;

    @Autowired
    ChucVuRepository chucVuRepository;

    @ModelAttribute("listChucVu")
    List<ChucVu> getChucVu(){
        return chucVuRepository.findAll();
    }

    @ModelAttribute("nv")
    NhanVien getNhanViens(){
        return new NhanVien();
    }

    @GetMapping("/hien-thi")
    public String hienThi(Model model){
        model.addAttribute("listNhanVien",nhanVienRepository.findAll());
        return "de1/hienThi";
    }

    @PostMapping("/add")
    public String add(Model model, @ModelAttribute("nv")@Valid NhanVien nhanVien, Errors errors){
        if(errors.hasErrors()){
            return "de1/hienThi";
        }
        nhanVienRepository.save(nhanVien);
        return "redirect:/de1/hien-thi";
    }

    @GetMapping("/view-update/{id}")
    public String viewUpdate(@PathVariable("id")Integer id, Model model){
        model.addAttribute("nhanVien",nhanVienRepository.findById(id).get());
        return "de1/viewUpdate";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable("id")Integer id, Model model){
        model.addAttribute("nhanVien",nhanVienRepository.findById(id).get());
        return "de1/detail";
    }

    @PostMapping("/update")
    public String update(NhanVien nhanVien){
        nhanVienRepository.save(nhanVien);
        return "redirect:/de1/hien-thi";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id")Integer id){
        nhanVienRepository.deleteById(id);
        return "redirect:/de1/hien-thi";
    }

    @GetMapping("/tim-kiem")
    public String timKiemTheoTen(@RequestParam(value = "hoTen",required = false)String hoTen,Model model){
        model.addAttribute("listNhanVien",nhanVienRepository.findNhanVienByHoTenContaining(hoTen));
        return "de1/hienThi";
    }

    @GetMapping("/sap-xep")
    public String sapXepTheoMaNV(Model model,@RequestParam("truongSapXep")String truongSapXep){
        Sort sort = Sort.by(Sort.Direction.DESC,truongSapXep);
        model.addAttribute("listNhanVien",nhanVienRepository.findAll(sort));
        return "de1/hienThi";
    }

    @GetMapping("/phan-trang")
    public String phanTrang(Model model,@RequestParam(name = "page",defaultValue = "0")Integer page){
        int pageSize = 2;
        Sort sort = Sort.by(Sort.Direction.DESC,"ten");
        Pageable pageable = PageRequest.of(page,pageSize,sort);
        model.addAttribute("listNhanVien",nhanVienRepository.findAll(pageable));
        return "de1/phanTrang";
    }

}
