package com.example.demo.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.models.login;

public interface loginservice {
	
	public ResponseEntity<login> adduser(login l);
	public  ResponseEntity< List<login>> getall();
	public ResponseEntity<login> deleteuser(String email);
	public ResponseEntity<login> getuser(String email);
	public ResponseEntity<login> updateuser(login l,String email);
	public  ResponseEntity<List<login>>  addall(List<login> l);
}
