package com.apiautomation.Modules;

import com.apiautomation.Payloads.RequestPojos.Booking;
import com.apiautomation.Payloads.RequestPojos.Bookingdates;
import com.apiautomation.Payloads.RequestPojos.TokenGeneration;
import com.apiautomation.Payloads.ResponsePojos.BookingResponse;
import com.apiautomation.Payloads.ResponsePojos.GeneratedToken;
import com.google.gson.Gson;

public class PayloadManager {
    Gson gson = new Gson();

    public String PayloadforCreateBooking()
    {
        Booking booking = new Booking();
        booking.setFirstname("Karthick");
        booking.setLastname("Udayakumar");
        booking.setTotalprice((150));
        booking.setDepositpaid(true);

        Bookingdates bookingdates = new Bookingdates();
        bookingdates.setCheckin("2025-09-09");
        bookingdates.setCheckout("2025-09-14");

        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Breakfast");

        String jsonRequestforCreateBooking = gson.toJson(booking);
        return jsonRequestforCreateBooking;
    }

    public BookingResponse CreateBookingResponse(String responseString)
    {
        BookingResponse bookingResponse = gson.fromJson(responseString, BookingResponse.class);
        return bookingResponse;
    }

    public Booking ResponseGetBooking(String responseString)
    {
        Booking booking = gson.fromJson(responseString,Booking.class);
        return booking;
    }

    public String PayloadforCreateTokem()
    {
        TokenGeneration tokenGeneration =new TokenGeneration();
        tokenGeneration.setUsername("admin");
        tokenGeneration.setPassword("password123");
        String jsonCreateToken = gson.toJson(tokenGeneration);
        return jsonCreateToken;
    }

    public GeneratedToken ResponseCreateToken(String responseString)
    {
        GeneratedToken generatedToken = gson.fromJson(responseString, GeneratedToken.class);
        return generatedToken;
    }

    public String PayloadforUpdateBooking()
    {
        Booking booking = new Booking();
        booking.setFirstname("Adam");
        booking.setLastname("Gilchrist");
        booking.setTotalprice((150));
        booking.setDepositpaid(true);

        Bookingdates bookingdates = new Bookingdates();
        bookingdates.setCheckin("2025-09-10");
        bookingdates.setCheckout("2025-09-15");

        booking.setBookingdates(bookingdates);
        booking.setAdditionalneeds("Lunch");

        String jsonRequestforUpdateBooking = gson.toJson(booking);
        return jsonRequestforUpdateBooking;
    }

    public Booking ResponseUpdateBooking(String responseString)
    {
        gson = new Gson();
        Booking booking = gson.fromJson(responseString, Booking.class);
        return booking;
    }
}
