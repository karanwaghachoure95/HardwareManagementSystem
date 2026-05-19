package com.example.hardwarweService.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Register {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	int id;
	private String name;
	private String mobNo;
	private String email;
	private String username;
	private String password;
	private String conformPassword;
	
}
