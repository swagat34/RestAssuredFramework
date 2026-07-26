package org.modularapiframework.Utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    public static String getProp(String prop){ return properties.getProperty(prop);}

    public static  void loadProperties(){
        properties = new Properties();

        // get env , if no env variable ,fall back to qa
        String env = System.getProperty("env");
        if(env==null || env.isEmpty()){
            env ="qa";
        }
        String configFile = System.getProperty("user.dir")+"src/test/resources/"+"config.properties";
        try{
            FileInputStream fis = new FileInputStream(new File(configFile));
            properties.load(fis);

        }catch (Exception e){
            System.out.println( e);
        }

    }
}
