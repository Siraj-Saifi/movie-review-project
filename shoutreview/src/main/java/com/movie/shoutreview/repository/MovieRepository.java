package com.movie.shoutreview.repository;

import com.movie.shoutreview.domain.Genre;
import com.movie.shoutreview.domain.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    public Movie findByTitle(String title);


    public List<Movie> findByGenre(Genre genre);
}
