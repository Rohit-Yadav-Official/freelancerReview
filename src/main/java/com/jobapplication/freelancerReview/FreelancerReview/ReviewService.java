package com.jobapplication.freelancerReview.FreelancerReview;

import java.util.List;

public interface ReviewService {

    List<FreeLancerReview> getAllReviews(Long freelancerId);
    boolean addReview(FreeLancerReview freeLancerReview);
    boolean deleteReview(Long id);
    boolean updateReview(FreeLancerReview freeLancerReview);
}
