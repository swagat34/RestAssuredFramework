package org.modularapiframework.Utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RestUtils {
    public static RequestSpecification requestSpecBuilder;
    public static ResponseSpecification responseSpecBuilder;

    public static RequestSpecification requestSpec(){
       return requestSpecBuilder = new RequestSpecBuilder()
               .setBaseUri(ConfigReader.getProp("url"))
                .setRelaxedHTTPSValidation()
                .log(LogDetail.ALL)
                .build();

    }

    public static ResponseSpecification responseSpec(){
      return  responseSpecBuilder = new ResponseSpecBuilder()
                .log(LogDetail.ALL)
                .expectContentType(ContentType.JSON)
                .build();
    }

}
