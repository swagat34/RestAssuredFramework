package org.modularapiframework.Utils;

import io.restassured.response.Response;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.ObjectMapper;

public class ObjectMapperWrapper {
    public static ObjectMapper objectMapper= new ObjectMapper();

    public static String serialise(Object o){

    return objectMapper.writeValueAsString(o);
    }

    public static <T> T deserialise(Response response, Class<T> clazz){
        try{
            String json = response.body().asString();
            return objectMapper.readValue(json,clazz);

        }catch (Exception e){
            throw new RuntimeException("Deserialisation failed : "+e);
        }


    }
}
