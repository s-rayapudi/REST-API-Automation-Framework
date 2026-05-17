Feature: Validating Google Maps Place APIs
@AddPlace @Regression
Scenario Outline: Verify if a new place is successfully added to Google Maps usingAddPlaceAPI
	Given AddPlaceAPI request payload with "<name>"  "<language>"  "<address>"
	When  user sends a "POST" request to "AddPlaceAPI"
	Then the API call is success with the status code 200
	And "status" message is "OK"
	And "scope" is "APP" in the response body
	And verify that the place_Id created "<name>" using "GetPlaceAPI"

Examples:
	| name 			 | language | address		|
	| Tea Shop       | Hindi 	| Center street | 
	| Biryani Centre | Urdu 	| Shah Ghouse   |
	| Burger King	 | English  | NYC           |
	| Dosa Place	 | Telugu 	| Manuguru      |
	
@DeletePlace @Regression	
Scenario: Verify if we are able to delete the already added place from Google Maps
	Given DeletePlaceAPI request payload
	When user sends a "POST" request to "DeletePlaceAPI"
	Then the API call is success with the status code 200
	And "status" message is "OK"