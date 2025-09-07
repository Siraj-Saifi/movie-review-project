package com.movie.shoutreview.controller;


import com.movie.shoutreview.domain.Movie;
import com.movie.shoutreview.domain.Review;
import com.movie.shoutreview.service.MovieService;
import com.movie.shoutreview.service.response.MovieResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/movie")
public class MovieController {

        @Autowired
        MovieService movieService;

        @GetMapping("/title")
        public MovieResponse findMovie(@RequestParam String title){
            return movieService.findMovie(title);
        }


        @GetMapping("/genre")
        public List<MovieResponse> findMoveByGenre(@RequestParam String genre){
            return movieService.findMoviesByGenre(genre);
        }

}
