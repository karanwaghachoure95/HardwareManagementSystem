package com.example.hardwarweService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hardwarweService.dao.HardwareDao;
import com.example.hardwarweService.entity.Register;

@Service
public class HardwareService {

	@Autowired
	private HardwareDao dao;
	
	
	public String save(Register user) {
		return dao.save(user);
	}


	public Register findByUsernameAndPassword(String username , String password) {
		return dao.findByUsernameAndPassword(username , password);
		
	}

}
