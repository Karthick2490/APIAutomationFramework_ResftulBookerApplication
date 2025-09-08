package com.apiautomation.BaseTest;

import com.apiautomation.Asserts.assertActions;
import com.apiautomation.EndPoints.APIConstants;
import com.apiautomation.Modules.PayloadManager;
import com.apiautomation.Payloads.ResponsePojos.GeneratedToken;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseClass {
    public static RequestSpecification requestSpecification;
    public static Response response;
    public static PayloadManager payloadManager;
    public static assertActions assertActions;
    public GeneratedToken generatedToken;
    @BeforeTest
    public void Setup()
    {
        payloadManager = new PayloadManager();
        assertActions = new assertActions();
        System.out.println("Starting the Test");
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(APIConstants.BASE_URL)
                .addHeader("Content-Type", "application/json")
                .build();

        requestSpecification = RestAssured.given(requestSpecification);
        requestSpecification.basePath(APIConstants.AUTH_URL);
        response = requestSpecification.when().body(payloadManager.PayloadforCreateTokem())
                .log().all().post();
        generatedToken = payloadManager.ResponseCreateToken(response.asString());
        System.out.println(response);
    }

    @AfterTest
    public void TearDown()
    {
        System.out.println("Closing the Test");
    }
}
