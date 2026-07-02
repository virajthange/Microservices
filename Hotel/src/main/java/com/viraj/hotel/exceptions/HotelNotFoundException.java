package com.viraj.hotel.exceptions;

public class HotelNotFoundException extends RuntimeException{
    public HotelNotFoundException(String msg) {
        super(msg);
    }

    public HotelNotFoundException() {
        super("Hotel not found ...");
    }
}
