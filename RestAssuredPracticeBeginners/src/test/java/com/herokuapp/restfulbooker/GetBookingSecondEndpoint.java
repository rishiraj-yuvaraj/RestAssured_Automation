package com.herokuapp.restfulbooker;

import java.util.List;

import org.testng.Assert;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetBookingSecondEndpoint {

	public void getBookingSecondEP() {
		Response response = RestAssured.get("https://restful-booker.herokuapp.com/booking/1.1");
		response.print();
		
		Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it is not");
		
		List<Integer> bookingEP = response.jsonPath().getList("totalprice");
		Assert.assertFalse(bookingEP.isEmpty(),"Booking EP should not be empty");
	}
}
