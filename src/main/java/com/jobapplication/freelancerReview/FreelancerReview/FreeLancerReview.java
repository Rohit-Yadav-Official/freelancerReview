package com.jobapplication.freelancerReview.FreelancerReview;


import jakarta.persistence.*;

@Entity
@Table(name="FreeLancerReview")
public class FreeLancerReview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    String review;
    int rating;
    Long reviewrId;
    String reviewerName;
    Long freelancerId;
    public FreeLancerReview(Long id, String title, String review, int rating, String reviewerName, Long freelancerId, Long reviewrId) {
        this.id = id;
        this.title = title;
        this.review = review;
        this.rating = rating;
        this.reviewerName = reviewerName;
        this.freelancerId = freelancerId;
        this.reviewrId = reviewrId;



    }

    public FreeLancerReview() {

    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
    public String getReviewerName() {
        return reviewerName;
    }
    public void setReviewerName(String reviewerName) {
        this.reviewerName = reviewerName;
    }

    public Long getFreelancerId() {
        return freelancerId;
    }

    public Long getReviewrId() {
        return reviewrId;
    }

    public void setReviewrId(Long reviewrId) {
        this.reviewrId = reviewrId;
    }

    public void setFreelancerId(Long freelancerId) {
        this.freelancerId = freelancerId;
    }
}
