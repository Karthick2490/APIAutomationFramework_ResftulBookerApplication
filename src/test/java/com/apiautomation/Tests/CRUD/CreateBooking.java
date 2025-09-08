package com.apiautomation.Tests.CRUD;

import com.apiautomation.BaseTest.BaseClass;
import com.apiautomation.EndPoints.APIConstants;
import com.apiautomation.Payloads.ResponsePojos.BookingResponse;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class CreateBooking extends BaseClass {

    @Owner("Karthick Udayakumar")
    @Description("Verify the Create Booking Feature")
    @Test(groups = "Reg", priority = 1)
    public void Test_CreateBooking_Positive()
    {
        requestSpecification = RestAssured.given(requestSpecification);
        response = requestSpecification.basePath(APIConstants.CREATE_UPDATE_URL)
                .when().body(payloadManager.PayloadforCreateBooking()).log().all().post();
        System.out.println(response.asString());
        BookingResponse bookingResponse = payloadManager.CreateBookingResponse(response.asString());
        assertActions.verifyStatusCode(response,200);
        assertActions.verifyStringKey(bookingResponse.getBooking().getFirstname(), "Karthick");
    }
}
