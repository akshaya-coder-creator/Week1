package automationExe;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class GetAllProductsusingparam {

		@Test
		public void getAllProducts()
		{
			RestAssured.given()
			  
			
			.when()
			 .get("https://automationexercise.com/api/productsList")
			 
			 .then()
			 .log().all();
		}

	}


