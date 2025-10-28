package com.ravi.projects.AirBnbApp.service;

import com.ravi.projects.AirBnbApp.dto.BookingDto;
import com.ravi.projects.AirBnbApp.dto.HotelDto;
import com.ravi.projects.AirBnbApp.dto.HotelInfoDto;
import com.ravi.projects.AirBnbApp.dto.HotelInfoRequestDto;

import java.util.List;

public interface HotelService {
    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id, HotelDto hotelDto);

    void deleteHotelById(Long id);

    void activateHotel(Long hotelId);

    HotelInfoDto getHotelInfoById(Long hotelId, HotelInfoRequestDto hotelInfoRequestDto);

    List<HotelDto> getAllHotels();
}
