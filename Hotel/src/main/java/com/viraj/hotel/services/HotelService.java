package com.viraj.hotel.services;

import com.viraj.hotel.entities.Hotel;

import java.util.List;

public interface HotelService {
    Hotel getHotelById(String id);
    
    List<Hotel> getAllHotels();


    Hotel create(Hotel hotel);
}
