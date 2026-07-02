package com.viraj.rating.exceptions;

public class RatingNotFoundException extends RuntimeException{
    public RatingNotFoundException(String ratingNotFound) {
        super(ratingNotFound);
    }

}
