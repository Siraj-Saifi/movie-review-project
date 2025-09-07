package com.movie.shoutreview.service;

import com.movie.shoutreview.domain.Movie;
import com.movie.shoutreview.domain.Review;
import com.movie.shoutreview.repository.MovieRepository;
import com.movie.shoutreview.repository.ReviewRepository;
import com.movie.shoutreview.service.response.ReviewResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private MovieRepository movieRepository;

    public void addReview(Review review){
        Movie movie = movieRepository.findById(review.getMovie().getId()).orElse(null);
        reviewRepository.save(review);
        // need to optimized
        //exception handling
        if(movie!=null){
            Double average = reviewRepository.getReviewAverage(movie.getId());
            movie.setRating(average);
            movieRepository.save(movie);
        }
    }

    public ReviewResponse getReviewById(Long reviewId){
        Optional<Review> review = reviewRepository.findById(reviewId);
        return review.map(Review::toReviewResponse).orElse(null);
    }
}
