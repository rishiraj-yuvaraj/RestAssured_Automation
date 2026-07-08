package com.herokuapp.restfulbooker;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetBookingEndPointTests extends BaseTest {

	@Test
	public void getBookingEndpointTest() {
		//set path params --> using RequestSpecification here --> extends BaseTest class here
		spec.pathParam("bookingId", 1.1);
		
		// 1. Get response with booking Ids
		//Response response = RestAssured.get("https://restful-booker.herokuapp.com/booking/1.1");
		Response response = RestAssured.given(spec).get("/booking/{bookingId}");
		response.print();

		// 2. Verify response 200
		Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it is not");

		// 3. Verify at least 1 booking id in response
		//common Type
		//String bookingEndpoint = response.jsonPath().getString("firstname");
		//Assert.assertFalse(bookingEndpoint.isEmpty(), "List of bookingEndpoint is empty, but it shouldn't be");

		SoftAssert softAssert = new SoftAssert();
		String actualFirstName = response.jsonPath().getString("firstname");
		softAssert.assertEquals(actualFirstName, "Susan", "FirstName in response is not as expected");

		String actualLastName = response.jsonPath().getString("lastname");
		softAssert.assertEquals(actualLastName, "Brown", "LastName in response is not as expected");

		int totalPrice = response.jsonPath().getInt("totalprice");
		softAssert.assertEquals(totalPrice, 411, "TotalPrice in response is not as expected");

		boolean depositPaid = response.jsonPath().getBoolean("depositpaid");
		softAssert.assertTrue(depositPaid, "depositPaid in response is not as expected");

		String bookingDatesCheckin = response.jsonPath().getString("bookingdates.checkin");
		softAssert.assertEquals(bookingDatesCheckin, "2026-02-03", "checkin in response is not as expected");

		String bookingDatesCheckOut = response.jsonPath().getString("bookingdates.checkout");
		softAssert.assertEquals(bookingDatesCheckOut, "2026-05-22", "checkout in response is not as expected");

		String additionalNeeds = response.jsonPath().getString("additionalneeds");
		softAssert.assertEquals(additionalNeeds, "Breakfast", "AdditionalNeeds in response is not as expected");

		softAssert.assertAll();
		
//	 {
//	  "firstname":"Susan",
//	  "lastname":"Brown",
//	  "totalprice":411,
//	  "depositpaid":true,
//	  "bookingdates":{"checkin":"2026-02-03","checkout":"2026-05-22"},
//	  "additionalneeds":"Breakfast"
//	  }

	}
}
