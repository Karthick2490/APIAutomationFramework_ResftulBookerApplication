package com.apiautomation.Tests.E2E;

import com.apiautomation.BaseTest.BaseClass;
import com.apiautomation.EndPoints.APIConstants;
import com.apiautomation.Payloads.RequestPojos.Booking;
import com.apiautomation.Payloads.ResponsePojos.BookingResponse;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import org.testng.ITestContext;
import org.testng.annotations.Test;

public class EndtoEndBookingFlow extends BaseClass {

    @Owner("Karthick Udayakumar")
    @Description("Verify Booking is created successfully")
    @Test(groups = "Reg", priority = 5)
    public void Test_CreateBookingFeature(ITestContext iTestContext) {
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_URL);
        response = RestAssured.given(requestSpecification)
                .when().body(payloadManager.PayloadforCreateBooking())
                .log().all().post();
        BookingResponse bookingResponse = payloadManager.CreateBookingResponse(response.asString());
        Integer bookingID = bookingResponse.getBookingid();
        iTestContext.setAttribute("BookingID", bookingID);
        assertActions.verifyStatusCode(response, 200);
        assertActions.verifyStringKeyNotNull(bookingResponse.getBookingid());
    }

    @Owner("Karthick Udayakumar")
    @Description("Verify Booking details is fetched successfully")
    @Test(groups = "Reg", priority = 6)
    public void Test_GetBookingFeature(ITestContext iTestContext) {
        Integer bookingID = (Integer) iTestContext.getAttribute("BookingID");
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_URL + "/" + bookingID);
        requestSpecification = RestAssured.given(requestSpecification);
        response = requestSpecification.when().log().all().get();
        assertActions.verifyStatusCode(response, 200);
    }

    @Owner("Karthick Udayakumar")
    @Description("Verify Booking details is fetched successfully")
    @Test(groups = "Reg", priority = 7)
    public void Test_UpdateBookingFeature(ITestContext iTestContext) {
        Integer bookingID = (Integer) iTestContext.getAttribute("BookingID");
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_URL + "/" + bookingID);
        requestSpecification = RestAssured.given(requestSpecification);
        response = requestSpecification.header("Cookie", "token=" +generatedToken.getToken())
                .when().body(payloadManager.PayloadforUpdateBooking())
                .log().all().put();
        Booking booking = payloadManager.ResponseUpdateBooking(response.asString());
        assertActions.verifyStringKey("Adam", booking.getFirstname());
        assertActions.verifyStatusCode(response, 200);
    }

    @Owner("Karthick Udayakumar")
    @Description("Verify Booking details is fetched successfully")
    @Test(groups = "Reg", priority = 8)
    public void Test_DeleteBookingFeature(ITestContext iTestContext) {
        Integer bookingID = (Integer) iTestContext.getAttribute("BookingID");
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_URL + "/" + bookingID);
        requestSpecification = RestAssured.given(requestSpecification);
        response = requestSpecification.header("Cookie", "token=" +generatedToken.getToken())
                .when().log().all().delete();
        assertActions.verifyStatusCode(response, 201);
    }

}
