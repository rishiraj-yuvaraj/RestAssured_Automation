package com.herokuapp.restfulbooker;
import static io.restassured.RestAssured.*;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.Cookies;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class HealthCheckTest extends BaseTest{

	@Test
	public void healthCheckTest(){
//	Adding ReqSpecification variable for BaseURI -> https://restful-booker.herokuapp.com
//This is how the code looks like before adding requestSpecification
//		given()
//		.when()
//			.get("https://restful-booker.herokuapp.com/ping")
//		.then()
//			.assertThat()
//			.statusCode(201);
		
		
		RequestSpecification spec = new RequestSpecBuilder()
				.setBaseUri("https://restful-booker.herokuapp.com")
				.build();
		
		
		given()
			.spec(spec)
		.when()
			.get("/ping")
		.then()
			.assertThat()
			.statusCode(201);
	}
	
	@Test
	public void headersAndCookiesTest() {
		//Also we can add header and cookie directly to the request specification even before we creating the actual response
		//Response response = RestAssured.given(spec).get("/ping");
		Response response = RestAssured.given(spec).header("TestHeaderName", "TestHeaderValue", null).cookie("TestCookieName", "TestCookieValue", null).get("/ping");
		
		//Get Headers
		Headers headers = response.getHeaders();
		System.out.println("Headers: " + headers);
		
		//Filtering only one header needed from headers
		Header serverHeader1 = headers.get("Server");
		System.out.println(serverHeader1.getName() + ": " + serverHeader1.getValue());
		
		//Alternate type of Filtering only one header needed from headers
		String serverHeader2 = response.getHeader("Server");
		System.out.println("Server: " + serverHeader2);
		
		//Get Cookies
		Cookies cookies = response.getDetailedCookies();
		System.out.println("Cookies: " + cookies);
		
	}
}
