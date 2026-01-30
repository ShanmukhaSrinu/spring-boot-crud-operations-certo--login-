package com.example.demo.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.models.login;
import com.example.demo.repository.loginrepository;
import com.example.demo.service.loginservice;

@Service
public class loginserviceimplementation implements loginservice {

@Autowired
loginrepository repo;
	
	@Override
	public ResponseEntity<login> adduser(login l) {
	
		return new ResponseEntity<>(repo.save(l),HttpStatus.CREATED);
		
		
	}

	@Override
	public  ResponseEntity< List<login>> getall() {
		
		return new ResponseEntity<>(repo.findAll(),HttpStatus.OK);
	}


	
	@Override
	public ResponseEntity<login> deleteuser(String email) {
	
		Optional<login> s=repo.findByEmail(email);
		if(s.isPresent()) {
			repo.delete(s.get());
			
			return new ResponseEntity<>(HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		
	}

	
	@Override
	public ResponseEntity<login> getuser(String email) {
			Optional<login>  s=repo.findByEmail(email);
			if(s.isPresent()) {
				return new ResponseEntity<>(s.get(),HttpStatus.OK);
			}
			else {
				return new ResponseEntity<>(HttpStatus.NOT_FOUND);
			}	
	}

	@Override
	public ResponseEntity<login> updateuser(login l, String email) {
	
		Optional<login>  s=repo.findByEmail(email);
		if(s.isPresent()) {
		
			s.get().setPassword(l.getPassword());
			s.get().setTerms(l.getTerms());
			s.get().setAddress(l.getAddress());
			return new ResponseEntity<>(repo.save(l),HttpStatus.CREATED);
		}
		else
		{
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		}

	@Override
	public  ResponseEntity<List<login>>  addall(List<login> l) {
		
		return new ResponseEntity<>(repo.saveAll(l),HttpStatus.CREATED);
	}

}
