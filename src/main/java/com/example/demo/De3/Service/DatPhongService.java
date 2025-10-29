package com.example.demo.De3.Service;

import com.example.demo.De3.Model.DatPhong;
import com.example.demo.De3.Model.Phong;
import com.example.demo.De3.Repository.DatPhongRepository;
import com.example.demo.De3.Repository.PhongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DatPhongService {
    @Autowired
    DatPhongRepository datPhongRepository;

    public List<DatPhong> getAll(){
        return datPhongRepository.findAll();
    }

    public DatPhong getById(Integer id){
        return datPhongRepository.findById(id).get();
    }

    public void add(DatPhong datPhong){
        datPhongRepository.save(datPhong);
    }

    public void update(DatPhong datPhong){
        datPhongRepository.save(datPhong);
    }

    public void delete(Integer id){
        datPhongRepository.deleteById(id);
    }

}
