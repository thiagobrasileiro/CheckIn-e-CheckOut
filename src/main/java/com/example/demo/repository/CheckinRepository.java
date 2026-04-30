package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Checkin;

public interface CheckinRepository extends JpaRepository <Checkin,Long>{

}
