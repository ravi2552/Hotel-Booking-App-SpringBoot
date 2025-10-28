package com.ravi.projects.AirBnbApp.service;

import com.ravi.projects.AirBnbApp.entity.Booking;

public interface CheckoutService {

    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);

}
