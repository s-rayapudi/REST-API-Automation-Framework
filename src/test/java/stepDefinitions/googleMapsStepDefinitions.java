package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.TestData;
import resources.Utilities;
import resources.endpointResources;

public class googleMapsStepDefinitions extends Utilities {

	ResponseSpecification resspec;
	RequestSpecification res;
	Response response;
	static String place_id;
	TestData testData = new TestData();

	@Given("AddPlaceAPI request payload with {string}  {string}  {string}")
	public void add_place_api_request_payload_with(String name, String language, String address) throws IOException {

		resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		res = given().spec(requestSpecification()).body(testData.addPlaceRequestPayload(name, language, address));
	}

	@When("user sends a {string} request to {string}")
	public void user_sends_a_request_to(String requestType, String resource) {

		endpointResources resources = endpointResources.valueOf(resource);
		if (requestType.equalsIgnoreCase("POST"))
			response = res.when().post(resources.getResource());
		else if (requestType.equalsIgnoreCase("GET"))
			response = res.when().get(resources.getResource());

	}

	@Then("the API call is success with the status code {int}")
	public void the_API_call_is_success_with_the_status_code(int statusCode) {

		assertEquals(response.getStatusCode(), 200);
	}

	@And("{string} message is {string}")
	public void status_message_is_OK(String key, String expectedMessage) {
		
		assertEquals(expectedMessage, getJsonPath(response, key));
	}

	@And("{string} is {string} in the response body")
	public void scope_is_in_the_response_body(String key, String expectedScope) {
		assertEquals(expectedScope, getJsonPath(response, key));
	}
	
	@Then("verify that the place_Id created {string} using {string}")
	public void verify_that_the_place_id_created_using(String expectedName, String resource) throws IOException {
	    place_id = getJsonPath(response, "place_id");
	    res = given().spec(requestSpecification()).queryParam("place_id", place_id);
	    user_sends_a_request_to("GET", resource);
	    String actualName = getJsonPath(response, "name");
	    assertEquals(expectedName, actualName);
	}
	
	@Given("DeletePlaceAPI request payload")
	public void delete_place_api_request_payload() throws IOException {
		res = given().spec(requestSpecification()).body(testData.deletPlaceRequestPayload(place_id));
	}
}
