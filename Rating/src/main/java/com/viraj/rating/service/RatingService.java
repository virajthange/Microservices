package com.viraj.rating.service;

import com.viraj.rating.entities.Rating;

import java.util.List;

public interface RatingService {
    public Rating getRating(String ratingId);
    public List<Rating> getAllRatings();
    public Rating createRating(Rating rating);
}
