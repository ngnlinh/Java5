package com.example.demo.De3.Controller;

import com.example.demo.De3.Model.DatPhong;
import com.example.demo.De3.Model.Phong;
import com.example.demo.De3.Repository.DatPhongRepository;
import com.example.demo.De3.Service.DatPhongService;
import com.example.demo.De3.Service.PhongService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Controller
@RequestMapping("/de3")
public class DatPhongController {
    @Autowired
    PhongService phongService;

    @Autowired
    DatPhongService datPhongService;

    @Autowired
    DatPhongRepository datPhongRepository;

    @ModelAttribute("listPhong")
    public List<Phong> getPhong(){
        return phongService.getAll();
    }

    @ModelAttribute("dp")
    public DatPhong getDatPhong(){
        return new DatPhong();
    }

    @GetMapping("/hien-thi")
    public String hienThi(Model model){
        model.addAttribute("listDatPhong",datPhongService.getAll());
        return "de3/hienThi";
    }

    @PostMapping("/add")
    public String add(Model model, @ModelAttribute("dp")@Valid DatPhong datPhong, Errors errors){
        if(errors.hasErrors()){
            return "de3/hienThi";
        }
        datPhongService.add(datPhong);
        return "redirect:/de3/hien-thi";
    }

    @GetMapping("/view-update/{id}")
    public String viewUpdate(Model model, @PathVariable("id")Integer id){
        model.addAttribute("datPhong",datPhongService.getById(id));
        return "de3/viewUpdate";
    }

    @GetMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id")Integer id){
        model.addAttribute("datPhong",datPhongService.getById(id));
        return "de3/detail";
    }

    @PostMapping("/update")
    public String update(Model model, @ModelAttribute("dp")@Valid DatPhong datPhong, Errors errors){
        if(errors.hasErrors()){
            return "de3/hienThi";
        }
        datPhongService.update(datPhong);
        return "redirect:/de3/hien-thi";
    }

    @GetMapping("/delete")
    public String delete(Model model, @RequestParam("id")Integer id){
        datPhongService.delete(id);
        return "redirect:/de3/hien-thi";
    }

    @GetMapping("/tim-kiem-1")
    public String timKiem(Model model,@RequestParam(value = "tenKhachHang",required = false)String tenKhachHang){
        model.addAttribute("listDatPhong",datPhongRepository.findDatPhongByTenKhachHangContaining(tenKhachHang));
        return "de3/hienThi";
    }

    @GetMapping("/tim-kiem")
    public String timKiem(Model model,
                          @RequestParam(value = "min", required = false) Integer min,
                          @RequestParam(value = "max", required = false) Integer max,
                          @RequestParam(value = "tenPhong", required = false) String tenPhong) {

        List<DatPhong> listDatPhong;

        if (tenPhong != null && !tenPhong.isEmpty()) {
            listDatPhong = datPhongRepository.findByTenPhong(tenPhong);
        } else if (min != null && max != null) {
            listDatPhong = datPhongRepository.findBySoDemDatBetween(min, max);
        } else {
            listDatPhong = datPhongService.getAll();
        }

        model.addAttribute("listDatPhong", listDatPhong);
        model.addAttribute("listPhong", phongService.getAll());
        return "de3/hienThi";
    }

    @GetMapping("/phan-trang")
    public String phanTrang(Model model,
                            @RequestParam(defaultValue = "0") int page) {

        int size = 5; // số phần tử trên 1 trang
        Pageable pageable = PageRequest.of(page, size);
        Page<DatPhong> datPhongPage = datPhongRepository.findAll(pageable);

        model.addAttribute("listDatPhong", datPhongPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", datPhongPage.getTotalPages());

        return "de3/phanTrang";
    }



}
