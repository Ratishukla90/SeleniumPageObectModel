package com.testingAcademy.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

        static Properties prop=new Properties();

        static {

            try {
                FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/src/test/resources/config.properties"
                );
                prop.load(fis);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    // Generic method
    public static String get(String key) {
        return prop.getProperty(key);
    }
    }

