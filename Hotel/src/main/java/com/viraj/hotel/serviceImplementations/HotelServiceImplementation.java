package com.viraj.hotel.serviceImplementations;

import com.viraj.hotel.entities.Hotel;
import com.viraj.hotel.exceptions.HotelNotFoundException;
import com.viraj.hotel.repositories.HotelRepository;
import com.viraj.hotel.services.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HotelServiceImplementation implements HotelService {
    private final HotelRepository hotelRepository;

    @Override
    public Hotel getHotelById(String id) {
        return hotelRepository.findById(id).orElseThrow(() -> new HotelNotFoundException("Hotel Not Found..."));
    }

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel create(Hotel hotel) {
        hotel.setId(UUID.randomUUID().toString());
        return hotelRepository.save(hotel);
    }
}
