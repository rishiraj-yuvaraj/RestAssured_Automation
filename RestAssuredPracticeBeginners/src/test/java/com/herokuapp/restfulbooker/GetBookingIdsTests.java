package com.herokuapp.restfulbooker;

import static org.testng.Assert.assertFalse;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class GetBookingIdsTests extends BaseTest {

	@Test
	public void GetBookingIdsWithoutFilterTest() {
		// 1. Get response with booking Ids
		Response response = RestAssured.given(spec).get("/booking");
		response.print();

		// 2. Verify response 200
		Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it is not");

		// 3. verify at least 1 booking id in response
		List<Integer> bookingIds = response.jsonPath().getList("bookingid");
		Assert.assertFalse(bookingIds.isEmpty(), "List of bookingIds is empty, but it shouldn't be");
	}
	
	@Test
	public void getBookingIdsWithFilterTest() {
		//0. Add Query parameter to spec
		spec.queryParam("firstname", "Rishi");
		
		//1. get booking with booking IDs
		//Response response = RestAssured.given(spec).get("/booking?firstname=Rishi"); --> removed the query inside the get and added query params to spec
		Response response = RestAssured.given(spec).get("/booking");
		response.print();
		
		//2. Verify response 200
		Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200, but it is not");
		
		//3. Verify atleast 1 booking id in response
		List<Integer> bookingIds = response.jsonPath().getList("bookingid");
		Assert.assertFalse(bookingIds.isEmpty(), "List of bookingIds is empty, but it shouldn't be");
	}
}
