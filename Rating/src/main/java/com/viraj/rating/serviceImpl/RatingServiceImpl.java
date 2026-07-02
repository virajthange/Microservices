package com.viraj.rating.serviceImpl;
import com.viraj.rating.entities.Rating;
import com.viraj.rating.exceptions.RatingNotFoundException;
import com.viraj.rating.repositories.RatingRepostitory;
import com.viraj.rating.service.RatingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {
    private final RatingRepostitory ratingRepostitory;

    @Override
    public Rating getRating(String ratingId) {
        return ratingRepostitory.findById(ratingId).orElseThrow(() -> new RatingNotFoundException("Rating not found"));
    }

    @Override
    public List<Rating> getAllRatings() {
        return ratingRepostitory.findAll();
    }

    @Override
    public Rating createRating(Rating rating) {
        rating.setId(UUID.randomUUID().toString());
        return ratingRepostitory.save(rating);
    }
}
