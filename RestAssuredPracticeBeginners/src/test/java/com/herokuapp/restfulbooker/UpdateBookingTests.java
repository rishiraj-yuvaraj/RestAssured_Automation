package com.herokuapp.restfulbooker;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UpdateBookingTests extends BaseTest {

	@Test
	public void updateBookingTest() {
		
		
//		{
//			"bookingid":766,
//			"booking":{
//				"firstname":"Mark",
//				"lastname":"Brown",
//				"totalprice":146,
//				"depositpaid":false,
//				"bookingdates":{
//					"checkin":"2015-09-12",
//					"checkout":"2025-08-31"
//						},
//				"additionalneeds":"Breakfast"
//					}
//			}
		
		//1. Create booking
		Response createResponse = createBooking();
		createResponse.print();
		
		//2. Get BookingID for new booking
		int bookingId = createResponse.jsonPath().getInt("bookingid");
		
		//3. Create a object
		JSONObject body = new JSONObject();
		body.put("firstname", "Aarthi");
		body.put("lastname", "Rishi");
		body.put("totalprice", 120);
		body.put("depositpaid", true);
		
		JSONObject bookingdates = new JSONObject();
		bookingdates.put("checkin", "2015-09-12");
		bookingdates.put("checkout", "2025-08-31");
		body.put("bookingdates", bookingdates);
		body.put("additionalneeds", "Baby crib");
		
		//Create TOKEN -> Got this from the restful-booker website itself
//		 "username" : "admin",
//		 "password" : "password123"
		
		//4. Update Booking response -> Basic Authentication will check for update if we don't give basic auth it will give forbidden error
		Response updateResponse = RestAssured.given(spec).auth().preemptive().basic("admin", "password123")
				.contentType(ContentType.JSON).body(body.toString())
				.put("/booking/" + bookingId);
		updateResponse.print();
		
		//5. Verification
		Assert.assertEquals(updateResponse.statusCode(), 200, "status code should be 200, but it is not");
		
		//Verify all fields
		SoftAssert softAssert = new SoftAssert();
		String actualFirstName = updateResponse.jsonPath().getString("firstname");
		softAssert.assertEquals(actualFirstName, "Aarthi", "FirstName in response is not as expected");

		String actualLastName = updateResponse.jsonPath().getString("lastname");
		softAssert.assertEquals(actualLastName, "Rishi", "LastName in response is not as expected");

		int totalPrice = updateResponse.jsonPath().getInt("totalprice");
		softAssert.assertEquals(totalPrice, 120, "TotalPrice in response is not as expected");

		boolean depositPaid = updateResponse.jsonPath().getBoolean("depositpaid");
		softAssert.assertTrue(depositPaid, "depositPaid should be true, but it is not");

		String bookingDatesCheckin = updateResponse.jsonPath().getString("bookingdates.checkin");
		softAssert.assertEquals(bookingDatesCheckin, "2015-09-12", "checkin in response is not as expected");

		String bookingDatesCheckOut = updateResponse.jsonPath().getString("bookingdates.checkout");
		softAssert.assertEquals(bookingDatesCheckOut, "2025-08-31", "checkout in response is not as expected");

		String additionalNeeds = updateResponse.jsonPath().getString("additionalneeds");
		softAssert.assertEquals(additionalNeeds, "Baby crib", "AdditionalNeeds in response is not as expected");

		softAssert.assertAll();
		
	}
}
