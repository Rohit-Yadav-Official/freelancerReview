package com.jobapplication.freelancerReview.FreelancerReview;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepo extends JpaRepository<FreeLancerReview, Long> {
    List<FreeLancerReview> findByFreelancerId(Long freelancerId);
}
