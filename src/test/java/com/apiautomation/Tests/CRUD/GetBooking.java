package com.apiautomation.Tests.CRUD;

import com.apiautomation.BaseTest.BaseClass;
import com.apiautomation.EndPoints.APIConstants;
import com.apiautomation.Payloads.RequestPojos.Booking;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class GetBooking extends BaseClass {
    @Owner("Karthick")
    @Description("Verify tge Get Booking Functionality")
    @Test(groups = "Reg", priority = 2)
    public void Test_GetBookingUsingBookingID()
    {
        requestSpecification = RestAssured.given(requestSpecification)
                .basePath(APIConstants.CREATE_UPDATE_URL +"/6119");
        response = requestSpecification.when().log().all().get();
        Booking booking = payloadManager.ResponseGetBooking(response.asString());
        assertActions.verifyStatusCode(response,200);
        assertActions.verifyStringKey(booking.getFirstname(),"Karthick");
    }

}
