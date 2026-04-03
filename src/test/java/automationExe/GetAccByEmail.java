package automationExe;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetAccByEmail {
	  @Test
	public void getaccbyemailusingparam()
	{
		RestAssured.given()
		.queryParam("email","rosy@123")
		 
		
		
		.when()
		 .get("https://automationexercise.com/api/getUserDetailByEmail")
		 
		 .then()
		  .log().all();
	}
	}

