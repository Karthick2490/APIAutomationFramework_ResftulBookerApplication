package com.apiautomation.Tests.CRUD;

import com.apiautomation.BaseTest.BaseClass;
import com.apiautomation.EndPoints.APIConstants;
import com.apiautomation.Payloads.RequestPojos.Booking;
import com.apiautomation.Payloads.ResponsePojos.BookingResponse;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class UpdateBooking extends BaseClass {
    @Owner("Karthick Udayakumar")
    @Description("Verify the Update Booking Functionality")
    @Test(groups = "Reg", priority = 3)
    public void Test_UpdateBookingFeature()
    {
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_URL +"/");
        requestSpecification = RestAssured.given(requestSpecification);
        response = requestSpecification.headers("Cookie", "token="+generatedToken.getToken())
                .when().body(payloadManager.PayloadforUpdateBooking())
                .log().all().put();
        Booking booking = payloadManager.ResponseUpdateBooking(response.asString());
        assertActions.verifyStatusCode(response,200);
        assertActions.verifyStringKey(booking.getFirstname(),"Adam");
        assertActions.verifyStringKey(booking.getLastname(),"Gilchrist");
    }
}
