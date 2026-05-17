package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.Location;
import pojo.addPlace;

public class TestData {
	public addPlace addPlaceRequestPayload(String name, String language, String address) {
		
		// TODO Auto-generated method stub
		addPlace ap = new addPlace();
		ap.setAccuracy(50);
		ap.setName(name);
		ap.setPhone_number("(+91) 984 802 2338");
		ap.setAddress(address);
		ap.setWebsite("https://rahulshettyacademy.com");
		ap.setLanguage(language);

		List<String> listOfTypes = new ArrayList<>();
		listOfTypes.add("shoe park");
		listOfTypes.add("shop");

		ap.setTypes(listOfTypes);

		Location l = new Location();

		l.setLat(-38.383494);
		l.setLng(33.427362);

		ap.setLocation(l);
		
		return ap;
	}
	
	public String deletPlaceRequestPayload(String place_id) {
		return "{\r\n    \"place_id\":\""+place_id+"\"\r\n}";
	}
}
