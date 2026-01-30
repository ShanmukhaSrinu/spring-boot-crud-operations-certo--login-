package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.login;
import com.example.demo.service.loginservice;



@RestController

@RequestMapping("/api/v1")
public class logincontroller {
private static final String Long = null;
@Autowired
loginservice service;
@PostMapping("/adduser")
public ResponseEntity<login> adduser(@RequestBody login l) {
	return service.adduser(l);
}
@GetMapping("/getusers")
public  ResponseEntity< List<login>> getall(){
	return service.getall();
}

@DeleteMapping("/deleteuser/{email}")
public ResponseEntity<login> deleteuser(@PathVariable String email) 
{
  return  service.deleteuser(email);

}

@GetMapping("/getuser/{email}")
public ResponseEntity<login> getuser(@PathVariable String email) {
	return service.getuser(email);
}

@PutMapping("/updateuser/{email}")
public ResponseEntity<login> updateuser(@RequestBody  login l, @PathVariable String email) {
	return service.updateuser(l, email);
}

@PostMapping("/addusers")
public  ResponseEntity<List<login>>  addall(@RequestBody List<login> l){
	return service.addall(l);
}

}
