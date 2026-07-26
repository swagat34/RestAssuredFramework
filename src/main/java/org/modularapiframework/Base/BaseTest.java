package org.modularapiframework.Base;

import org.modularapiframework.TestData.TestData;
import org.modularapiframework.TestData.TestDataLoader;

public class BaseTest {

public static TestData testdata = null;


    public static TestData readDataFromDataLoader(String path , String testCaseName){
        testdata = new TestDataLoader().getYamlData(path,testCaseName);
        return testdata;
    }


}
