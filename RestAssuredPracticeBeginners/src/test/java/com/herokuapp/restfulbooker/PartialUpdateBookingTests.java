package com.herokuapp.restfulbooker;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class PartialUpdateBookingTests extends BaseTest{

	@Test
	public void partialUpdateBookingTest() {
		
		//We need to partialUpdate only firstname, lastname, Checkin and Checkout
		
		//1. Create Booking 
		Response createResponse = createBooking();
		createResponse.print();
		
		//2. Get booking id for new booking
		int bookingId = createResponse.jsonPath().getInt("bookingid");
		
		//2.1 --> Recent include --> set path parameter
		spec.pathParam("bookingId", bookingId);
		//spec.param("bookingId", createResponse.jsonPath().getInt("bookingid")); //Another way to lesser code line -> we can delete Get booking id for new booking by using this code
		
		
		//3. Create an object
		JSONObject body = new JSONObject();
		body.put("firstname", "Aarthi");
		body.put("lastname", "Rishi");
		
		JSONObject bookingDates = new JSONObject();
		bookingDates.put("checkin", "2015-10-12");
		bookingDates.put("checkout", "2025-10-01");
		body.put("bookingdates", bookingDates);
		
		//4. Partial Update Booking response(Coded 2 ways)
//		Response partialUpdateResponse = RestAssured.given(spec).auth().preemptive()
//				.basic("admin", "password123").contentType(ContentType.JSON).body(body.toString())
//				.patch("/booking/" + bookingId); //Used Get booking id for new booking variable
		Response partialUpdateResponse = RestAssured.given(spec).auth().preemptive()
				.basic("admin", "password123").contentType(ContentType.JSON).body(body.toString())
				.patch("/booking/{bookingId} "); //used path parameters
		partialUpdateResponse.print();
		
		//5. Verification
		Assert.assertEquals(partialUpdateResponse.statusCode(), 200, "status code should be 200 but it is not");
		
		SoftAssert softAssert = new SoftAssert();
		String actualFirstName = partialUpdateResponse.jsonPath().getString("firstname");
		softAssert.assertEquals(actualFirstName, "Aarthi", "FirstName in response is not as expected");
		
		String actualLastName = partialUpdateResponse.jsonPath().getString("lastname");
		softAssert.assertEquals(actualLastName, "Rishi", "LastName in response is not as expected");
		
		int totalPrice = partialUpdateResponse.jsonPath().getInt("totalprice");
		softAssert.assertEquals(totalPrice, 150, "TotalPrice in response is not as expected");

		boolean depositPaid = partialUpdateResponse.jsonPath().getBoolean("depositpaid");
		softAssert.assertFalse(depositPaid, "depositPaid should be false, but it is not");

		String bookingDatesCheckin = partialUpdateResponse.jsonPath().getString("bookingdates.checkin");
		softAssert.assertEquals(bookingDatesCheckin, "2015-10-12", "checkin in response is not as expected");

		String bookingDatesCheckOut = partialUpdateResponse.jsonPath().getString("bookingdates.checkout");
		softAssert.assertEquals(bookingDatesCheckOut, "2025-10-01", "checkout in response is not as expected");

		String additionalNeeds = partialUpdateResponse.jsonPath().getString("additionalneeds");
		softAssert.assertEquals(additionalNeeds, "Baby crib", "AdditionalNeeds in response is not as expected");

		softAssert.assertAll();

	}
}
