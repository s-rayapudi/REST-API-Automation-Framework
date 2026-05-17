package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utilities {
	public static RequestSpecification req;
	public RequestSpecification requestSpecification() throws IOException {
		if(req == null) {
			PrintStream logger = new PrintStream(new FileOutputStream("logging.txt"));
			req = new RequestSpecBuilder()
												.setBaseUri(Utilities.getBaseUrl())
												.addQueryParam("key", "qaclick123")
												.addFilter(RequestLoggingFilter.logRequestTo(logger))
												.addFilter(ResponseLoggingFilter.logResponseTo(logger))
												.setContentType(ContentType.JSON).build();
			
			return req;
		}
		return req;
	}
	
	public static String getBaseUrl() throws IOException {
		Properties properties = new Properties();
		FileInputStream inputFile = new FileInputStream("C:\\Users\\sande\\eclipse-workspace\\APIAutomationFramework\\src\\test\\java\\resources\\global.properties");
		properties.load(inputFile);
		return properties.getProperty("baseUrl");
	}
	
	public String getJsonPath(Response response, String key) {
		String responseBody = response.asString();
		JsonPath jsonPath = new JsonPath(responseBody);
		return jsonPath.get(key).toString();
	}
}
