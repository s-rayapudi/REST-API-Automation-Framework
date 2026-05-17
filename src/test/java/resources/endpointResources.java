package resources;

public enum endpointResources {
	AddPlaceAPI("/maps/api/place/add/json"),
	GetPlaceAPI("/maps/api/place/get/json"),
	DeletePlaceAPI("/maps/api/place/delete/json");

	private String resource;

	endpointResources(String resource) {
		this.resource = resource;
	}

	public String getResource() {
		return resource;
	}

}
