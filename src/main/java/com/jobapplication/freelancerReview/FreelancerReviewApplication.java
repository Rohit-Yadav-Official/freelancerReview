package com.jobapplication.freelancerReview;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@EnableFeignClients
@SpringBootApplication
public class FreelancerReviewApplication {

	public static void main(String[] args) {
		SpringApplication.run(FreelancerReviewApplication.class, args);
	}

}
