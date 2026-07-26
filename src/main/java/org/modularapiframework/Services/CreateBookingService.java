package org.modularapiframework.Services;

import io.restassured.response.Response;
import org.modularapiframework.Pojo.request.CreateBookingRequest;
import org.modularapiframework.Pojo.response.CreateBookingResponse;
import org.modularapiframework.TestData.TestData;
import org.modularapiframework.Utils.ObjectMapperWrapper;
import org.testng.Assert;

public class CreateBookingService {

    public static String createPayload(TestData testData){

        CreateBookingRequest cs = new CreateBookingRequest();
        cs.setAdditionalneeds(testData.getOtherParams().get("additionalNeeds"));
        cs.setFirstname("JIM");
        cs.setLastname("BEAN");
        cs.setFirstname("JIM");
        cs.setFirstname("JIM");
        cs.setFirstname("JIM");
        cs.setFirstname("JIM");
        cs.setTotalprice(150);
        cs.setDepositpaid(true);

       CreateBookingRequest.Bookingdates b = new CreateBookingRequest.Bookingdates();
        b.setCheckin("2019-01-01");
        b.setCheckout("2020-01-01");
        cs.setBookingdates(b);
      return  ObjectMapperWrapper.serialise(cs);
    }

    public static void validateResponseStatusCode(Response response, String statusCode) {
        Assert.assertEquals(String.valueOf(response.getStatusCode()),statusCode);
    }

    public static CreateBookingResponse deserialize(Response response){
        return ObjectMapperWrapper.deserialise(response, CreateBookingResponse.class);

    }


    public static void validateBusinessRules(CreateBookingResponse createBookingResponse, TestData testData) {
        Assert.assertEquals(createBookingResponse.getBooking().getAdditionalneeds(),testData.getOtherParams().get("additionalNeeds"));
    }
}
