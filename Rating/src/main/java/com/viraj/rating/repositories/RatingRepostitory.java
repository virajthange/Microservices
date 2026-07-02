package com.viraj.rating.repositories;

import com.viraj.rating.entities.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepostitory extends JpaRepository<Rating, String> {
}
