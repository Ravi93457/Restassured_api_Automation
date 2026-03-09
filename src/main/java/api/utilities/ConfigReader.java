package api.utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	
	static Properties properties;
	
	static {
		try {
			FileReader file= new FileReader(".//src/test/resources/config.properties");
			
			properties= new Properties();
		   properties.load(file);
		
		
		}catch(IOException e) {
			e.printStackTrace();
		}
		
		
	}
	
	public static String getProperty(String key) {
		return properties.getProperty(key);
	}
	
	
	
	
	
}
