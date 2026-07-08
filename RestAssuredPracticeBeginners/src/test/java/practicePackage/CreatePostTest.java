package practicePackage;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreatePostTest {

	@Test
	public static void createPostTests() {
		//Creating JSON
		Response response = createRequest();
		
		//Verification of status code
		Assert.assertEquals(response.getStatusCode(), 500, "Status code should be 200, but it is not");
		
		//Verify all fields
		SoftAssert softAssert = new SoftAssert();
		
		String actualFirstName = response.jsonPath().getString("booking.firstName");
		softAssert.assertEquals(actualFirstName, "Rishi", "first name in response is not expected");
		
		String actualLastName = response.jsonPath().getString("booking.lastName");
		softAssert.assertEquals(actualLastName, "Raj", "LastName in response is not expected");
		
		softAssert.assertAll();
		
	
	
	}

	
	//cut from this line and paste it in BaseTest
	protected static Response createRequest() {
		JSONObject body = new JSONObject();
		body.put("firstName", "Rishi");
		body.put("lastName", "Raj");
		
		
		//Get response first 
		Response response = RestAssured.given().contentType(ContentType.JSON).body(body.toString()).post("https://restful-booker.herokuapp.com/booking");
		return response;
	}
}
