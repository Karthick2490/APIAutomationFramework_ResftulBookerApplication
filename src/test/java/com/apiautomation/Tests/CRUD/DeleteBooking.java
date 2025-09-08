package com.apiautomation.Tests.CRUD;

import com.apiautomation.BaseTest.BaseClass;
import com.apiautomation.EndPoints.APIConstants;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class DeleteBooking extends BaseClass {
    @Owner("Karthick Udayakumar")
    @Description("Verify the Delete Booking Feature")
    @Test(groups = "Reg", priority = 4)
    public void Test_DeleteBooking_Positive() {
        requestSpecification.basePath(APIConstants.CREATE_UPDATE_URL +"/3332");
        requestSpecification = RestAssured.given(requestSpecification);
        response = requestSpecification.header("Cookie", "token="+generatedToken.getToken())
                .when().log().all().delete();
        assertActions.verifyStatusCode(response,201);
        assertActions.verifyStringKey(response.asString(), "Created");
    }
}
