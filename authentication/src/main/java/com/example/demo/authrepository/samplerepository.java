package com.example.demo.authrepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.authentity.sampeentity;

@Repository
public interface samplerepository extends JpaRepository<sampeentity,Long>{
	sampeentity findByEmail(String Email);
}
