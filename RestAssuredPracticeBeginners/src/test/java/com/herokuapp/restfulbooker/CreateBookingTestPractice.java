package com.herokuapp.restfulbooker;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateBookingTestPractice extends BaseTest{

	@Test
	public void createBookingTestPractice() {
		
		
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

		
		//1. Create a object
		Response response = createBooking();
		response.print();
		
		//3. Verification
		Assert.assertEquals(response.statusCode(), 200, "status code should be 200, but it is not");
		
		//Verify all fields
		SoftAssert softAssert = new SoftAssert();
		String actualFirstName = response.jsonPath().getString("booking.firstname");
		softAssert.assertEquals(actualFirstName, "Rishi", "FirstName in response is not as expected");

		String actualLastName = response.jsonPath().getString("booking.lastname");
		softAssert.assertEquals(actualLastName, "Raj", "LastName in response is not as expected");

		int totalPrice = response.jsonPath().getInt("booking.totalprice");
		softAssert.assertEquals(totalPrice, 150, "TotalPrice in response is not as expected");

		boolean depositPaid = response.jsonPath().getBoolean("booking.depositpaid");
		softAssert.assertFalse(depositPaid, "depositPaid should be false, but it is not");

		String bookingDatesCheckin = response.jsonPath().getString("booking.bookingdates.checkin");
		softAssert.assertEquals(bookingDatesCheckin, "2015-09-12", "checkin in response is not as expected");

		String bookingDatesCheckOut = response.jsonPath().getString("booking.bookingdates.checkout");
		softAssert.assertEquals(bookingDatesCheckOut, "2025-08-31", "checkout in response is not as expected");

		String additionalNeeds = response.jsonPath().getString("booking.additionalneeds");
		softAssert.assertEquals(additionalNeeds, "Baby crib", "AdditionalNeeds in response is not as expected");

		softAssert.assertAll();
		
	}


}
