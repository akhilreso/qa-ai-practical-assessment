package com.argenx.WebAutomation.utillib;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import com.argenx.WebAutomation.base.BaseLib;

public class PropertyReader extends BaseLib {

    private static File directory = new File(".");

    static FileInputStream fip ;
    public static Properties setup_properties() throws IOException {

        try {

            properties = new Properties();

            File fileName = new File(GlobalVariables.getPropertiesPath() + GlobalVariables.PROPERTY_FILE_NAME);
            fip = new FileInputStream(fileName);
            properties.load(fip);

        } catch (Exception e) {
        	fip.close();
            System.out.println(e.getMessage());
        }
        return properties;

    }
}
