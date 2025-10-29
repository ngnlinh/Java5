package com.example.demo.De3.Repository;

import com.example.demo.De3.Model.Phong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface PhongRepository extends JpaRepository<Phong,Integer> {
}
