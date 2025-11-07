package com.employee.employeemanagement;

import com.employee.employeemanagement.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class EmployeemanagementApplicationTests {
	@Autowired
	private EmailService emailService;
	@Test
	void contextLoads() {
	}

	@Test
	public void sendMail(){
		emailService.sendEmail(
				"mohdshami8199@gmail.com",
				"today learing",
				"beware of wild dog and cunning people who are always there to pull u back"
		);
	}

}
