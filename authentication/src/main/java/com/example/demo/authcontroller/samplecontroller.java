package com.example.demo.authcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.authentity.sampeentity;
import com.example.demo.authrepository.samplerepository;


@RestController
public class samplecontroller{
@Autowired
 samplerepository repo;
@PostMapping("/register")
public String register(@RequestBody sampeentity en) {
	try {
		sampeentity exisitinguser=repo.findByEmail(en.getEmail());
		if(exisitinguser!=null) {
			return "already existing";
		}
		repo.save(en);
		return "success";
	}
	catch(Exception e){
		e.printStackTrace();
	}
	return null;
}
@PostMapping("/login")
public String login(@RequestBody sampeentity en) {
	try {
		sampeentity exisitinguser=repo.findByEmail(en.getEmail());
		if(exisitinguser==null) {
			return "email not exist";
		}
		if(exisitinguser.getPassword().equals(en.getPassword()))
		{
			return "login success";
		}
		else{
			return "invaild password";
		}
	}
	catch(Exception e){
		e.printStackTrace();
	}
	return null;
}

}
