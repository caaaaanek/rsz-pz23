package com.ua.moviestore.repository.jpa;

import com.ua.moviestore.domain.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewJpaRepository extends JpaRepository<Review, Long> {

    List<Review> findByMovieIdOrderById(Long movieId);

    Page<Review> findByMovieId(Long movieId, Pageable pageable);
}
