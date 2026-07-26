package org.modularapiframework.TestData;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = false)
public class TestData {
    @JsonProperty(value = "urls")
    private Map<String, String> urls;
    @JsonProperty(value = "headers")
    private Map<String, String> headers;
    @JsonProperty(value = "otherParams")
    private Map<String, String> otherParams;

}
