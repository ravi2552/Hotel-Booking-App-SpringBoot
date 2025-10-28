package com.ravi.projects.AirBnbApp.service;

import com.ravi.projects.AirBnbApp.dto.BookingDto;
import com.ravi.projects.AirBnbApp.dto.BookingRequest;
import com.ravi.projects.AirBnbApp.dto.GuestDto;
import com.ravi.projects.AirBnbApp.dto.HotelReportDto;
import com.ravi.projects.AirBnbApp.entity.enums.BookingStatus;
import com.stripe.exception.StripeException;
import com.stripe.model.Event;

import java.time.LocalDate;
import java.util.List;

public interface BookingService {

    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<Long> guestIdList);

    String initiatePayments(Long bookingId);

    void capturePayment(Event event);

    void cancelBooking(Long bookingId);

    BookingStatus getBookingStatus(Long bookingId);

    List<BookingDto> getAllBookingsByHotelId(Long hotelId);

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDto> getMyBookings();
}

