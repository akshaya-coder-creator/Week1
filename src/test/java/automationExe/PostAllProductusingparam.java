package automationExe;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
public class PostAllProductusingparam {
		
		@Test
		public void postProducts()
		{
			RestAssured.given()
			
			.when()
			.post("https://automationexercise.com/api/productsList")
			
			.then()
			.log().all();
		}

	}


