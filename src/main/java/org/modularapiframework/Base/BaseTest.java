package org.modularapiframework.Base;

import org.modularapiframework.TestData.TestData;
import org.modularapiframework.TestData.TestDataLoader;
import org.testng.annotations.BeforeTest;

import static org.modularapiframework.Utils.ConfigReader.loadProperties;

public class BaseTest {

public static TestData testdata = null;

    @BeforeTest
    public void readConfig(){
        loadProperties();
    }


    public static TestData readDataFromDataLoader(String path , String testCaseName){
        testdata = new TestDataLoader().getYamlData(path,testCaseName);
        return testdata;
    }


}
