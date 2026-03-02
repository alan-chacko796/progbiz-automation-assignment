package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	
	public static Properties loadProperties() {

		Properties prop = new Properties();

		try {
			InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");

			if (input == null) {
				throw new RuntimeException("config.properties not found in resources folder");
			}

			prop.load(input);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return prop;
	}

}
