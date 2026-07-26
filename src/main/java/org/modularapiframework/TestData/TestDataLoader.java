package org.modularapiframework.TestData;

import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileInputStream;

public class TestDataLoader {


    public  TestData getYamlData(String path , String testCaseName){
        Yaml yamldata = new Yaml();
        FileInputStream fs = null ;
        try{
            fs = new FileInputStream(new File(path));


        }catch(Exception e){
            System.out.println(e);
        }
        TestDataYamlWrapper testDatawrapper = yamldata.loadAs(fs,TestDataYamlWrapper.class);
        TestData testData = testDatawrapper.getTestHeaderMap().get(testCaseName);
        return testData;
    }

}
