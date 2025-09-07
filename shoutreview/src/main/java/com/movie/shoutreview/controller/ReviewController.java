package com.movie.shoutreview.controller;

import com.movie.shoutreview.domain.Review;
import com.movie.shoutreview.service.ReviewService;
import com.movie.shoutreview.service.request.ReviewRequest;
import com.movie.shoutreview.service.response.ReviewResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/review")
public class ReviewController {

    @Autowired
    ReviewService reviewService;

    @PostMapping("/add")
    public void addReview(@RequestBody ReviewRequest reviewRequest){
        reviewService.addReview(reviewRequest.toReview());
    }

    @GetMapping("/find")
    public ReviewResponse getReview(@RequestBody Long reviewId){
        return reviewService.getReviewById(reviewId);
    }
}
