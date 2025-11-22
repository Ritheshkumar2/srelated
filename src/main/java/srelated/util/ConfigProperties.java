package srelated.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigProperties {
	
	private static Properties prop;
	public static String configproperties(String key) throws IOException {
		FileInputStream fis=new FileInputStream("");
		if(prop==null) {
			prop=new Properties();
			prop.load(fis);
		}
		return prop.getProperty(key);
		
	}

}
