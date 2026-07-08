package com.herokuapp.restfulbooker;

import org.json.JSONObject;
import org.testng.annotations.BeforeMethod;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseTest {
	protected RequestSpecification spec;
	
	@BeforeMethod
	public void setUp() {
		spec = new RequestSpecBuilder()
				.setBaseUri("https://restful-booker.herokuapp.com").build();
	}

	protected Response createBooking() {
		JSONObject body = new JSONObject();
		body.put("firstname", "Rishi");
		body.put("lastname", "Raj");
		body.put("totalprice", 150);
		body.put("depositpaid", false);
		
		JSONObject bookingdates = new JSONObject();
		bookingdates.put("checkin", "2015-09-12");
		bookingdates.put("checkout", "2025-08-31");
		body.put("bookingdates", bookingdates);
		body.put("additionalneeds", "Baby crib");
		
		
		//2. Get response
		Response response = RestAssured.given(spec).contentType(ContentType.JSON)
				.body(body.toString()).post("/booking");
		return response;
}
}
