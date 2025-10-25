package com.jobapplication.freelancerReview;

import com.jobapplication.freelancerReview.FreelancerReview.FreeLancerReview;
import com.jobapplication.freelancerReview.FreelancerReview.ReviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/freelancerReview")
@RestController
public class ReviewsControllers {

    private final ReviewService reviewService;

    // Constructor Injection
    public ReviewsControllers(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @GetMapping
    public ResponseEntity<List<FreeLancerReview>> getAllReviews(@RequestParam Long freelancerId) {
        List<FreeLancerReview> reviews = reviewService.getAllReviews(freelancerId);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> postReview(@RequestBody FreeLancerReview freeLancerReview) {
        boolean posted = reviewService.addReview(freeLancerReview);
        if (posted) {
            return new ResponseEntity<>("Review posted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("Failed to post review", HttpStatus.BAD_REQUEST);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> putReview(@PathVariable Long id, @RequestBody FreeLancerReview freeLancerReview) {
        freeLancerReview.setId(id); // Set the ID from the path variable
        boolean updated = reviewService.updateReview(freeLancerReview);
        if (updated) {
            return new ResponseEntity<>("Review updated successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("Failed to update review", HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReview(@PathVariable Long id) {
        boolean deleted = reviewService.deleteReview(id);
        if (deleted) {
            return new ResponseEntity<>("Review deleted successfully", HttpStatus.OK);
        }
        return new ResponseEntity<>("Failed to delete review", HttpStatus.NOT_FOUND);
    }
}
