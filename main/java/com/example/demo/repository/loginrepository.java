package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.models.login;
@Repository
public interface loginrepository extends JpaRepository<login, Long> {

	

	Optional<login> findByEmail(String email);







}
