package com.example.demo.De3.Service;

import com.example.demo.De3.Model.Phong;
import com.example.demo.De3.Repository.PhongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class PhongService {
    @Autowired
    PhongRepository phongRepository;

    public List<Phong> getAll(){
        return phongRepository.findAll();
    }

}
