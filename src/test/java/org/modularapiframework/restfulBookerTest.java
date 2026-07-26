package org.modularapiframework;

import PojowithoutLombok.requests.createBookingWithoutLombok.BookingDates;
import PojowithoutLombok.requests.createBookingWithoutLombok.createBooking;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.modularapiframework.Base.BaseTest;
import org.modularapiframework.Pojo.response.CreateBookingResponse;
import org.modularapiframework.Services.CreateBookingService;
import org.modularapiframework.TestData.TestData;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class restfulBookerTest extends BaseTest {

    @Test
    public void createBookingTest1(){
        String body = "{\n" +
                "    \"firstname\" : \"Jim\",\n" +
                "    \"lastname\" : \"Brown\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}";

        createBooking c = new createBooking();
        BookingDates b = new BookingDates();
        c.setAdditionalneeds("Breakfast");
        c.setFirstname("jim");
        c.setLastname("ham");
        c.setTotalprice(111);
        c.setDepositpaid(false);
        b.setCheckin("2018-01-01");
        b.setCheckout("2019-01-01");
        c.setBookingdates(b);





    String r =    given().log().all()
                .baseUri("https://restful-booker.herokuapp.com/booking")
                .body(c)
                .contentType(ContentType.JSON)
                .when()
                .post()
                .then()
                .statusCode(200)
                .log()
                .all()
                .extract()
                .response().asString();
    JsonPath js = new JsonPath(r);
    String a = js.get("booking.additionalneeds").toString();
        System.out.printf( a);
        Assert.assertEquals(a,c.getAdditionalneeds());



    }

    @Test
    public void createBookingOptimised(){
        // Read Test data
       TestData testData = readDataFromDataLoader("/Users/apple/Downloads/API_MODULAR_FRAMEWORK/src/test/resources/CreateBookingTestdata.yaml","createBooking");

        // create payload

      String payload =  CreateBookingService.createPayload(testdata);
        //fire api
        RequestSpecification request = given().baseUri(testdata.getUrls().get("apiurls"))
                .relaxedHTTPSValidation().log().all().contentType(ContentType.JSON)
                .basePath(testdata.getUrls().get("apiendpoint"))
                .body(payload);
        Response response =  request.when().post().then().log().all().extract().response();
        System.out.println(response.statusCode());

        // validate response
        CreateBookingService.validateResponseStatusCode(response,testdata.getOtherParams().get("statusCode"));
        // validate business logic - Deserialise
        CreateBookingResponse createBookingResponse = CreateBookingService.deserialize(response);
        CreateBookingService.validateBusinessRules(createBookingResponse, testData);

    }
}
