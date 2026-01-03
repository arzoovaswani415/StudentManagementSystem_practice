package com.studentManagement.studentManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StudentManagementApplication {

	public static void main(String[] args) {
		ApplicationContext applicationContext=SpringApplication.run(StudentManagementApplication.class, args);
	}

}
