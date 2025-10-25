package com.jobapplication.freelancerReview.FreelancerReview.impl;

import com.jobapplication.freelancerReview.FreelancerReview.FreeLancerReview;
import com.jobapplication.freelancerReview.FreelancerReview.ReviewRepo;
import com.jobapplication.freelancerReview.FreelancerReview.ReviewService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceimpl implements ReviewService {

  public  ReviewRepo repo;
  public ReviewServiceimpl(ReviewRepo repo) {
      this.repo = repo;

  }

    @Override
    public List<FreeLancerReview> getAllReviews(Long freelancerId) {

      List<FreeLancerReview> reviews = repo.findByFreelancerId(freelancerId);
      if(reviews.isEmpty()){
          return null;
      }
      return reviews;
    }

    @Override
    public boolean addReview(FreeLancerReview review) {

      if(review==null){
          return false;
      }
      repo.save(review);
      return true;
    }

    @Override
    public boolean deleteReview(Long id) {

      if(id==null){
          return false;
      }
      if(repo.existsById(id)){
          repo.deleteById(id);
          return true;
      }

      return false;
    }
    @Override
    public boolean updateReview(FreeLancerReview review) {

      if(review==null){
          return false;
      }
      if(repo.existsById(review.getId())){
          repo.save(review);
          return true;
      }
      return false;
    }
}
