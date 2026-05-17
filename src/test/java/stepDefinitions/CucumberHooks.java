package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class CucumberHooks {
	@Before("@DeletePlace")
	public void beforeSceanrio() throws IOException {
		googleMapsStepDefinitions m = new googleMapsStepDefinitions();
		m.add_place_api_request_payload_with("Met Life", "Japanese", "Atlanta");
		m.user_sends_a_request_to("POST", "AddPlaceAPI");
		m.verify_that_the_place_id_created_using("Met Life", "GetPlaceAPI");
	}
}
