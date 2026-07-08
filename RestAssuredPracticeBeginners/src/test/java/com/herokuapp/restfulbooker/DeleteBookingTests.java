package com.herokuapp.restfulbooker;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class DeleteBookingTests extends BaseTest{

	@Test
	public void deleteBookingTest() {
		//1. Create a booking
		Response createResponse = createBooking();
		createResponse.print();
		
		//2. Get booking id 
		int bookingId = createResponse.jsonPath().getInt("bookingid");
				
		//3. Delete Booking Response
		Response deleteResponse = RestAssured.given(spec).auth().preemptive()
				.basic("admin", "password123")
				.delete("https://restful-booker.herokuapp.com/booking/" + bookingId);
		
		//4. Verification
		Assert.assertEquals(deleteResponse.statusCode(), 201, "Status code should be 201, but it is not");
		
		Response responseGet = RestAssured.get("https://restful-booker.herokuapp.com/booking/" + bookingId);
		responseGet.print();
		
		Assert.assertEquals(responseGet.getBody().asString(), "Not Found", "Body should be 'Not Found', but it's not");
	}
}
