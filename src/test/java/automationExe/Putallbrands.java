package automationExe;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
public class Putallbrands {
		@Test
		public void putallbrandlist()
		{
			RestAssured.given()
			
			.when()
			 .put("https://automationexercise.com/api/brandsList")
			 
			 .then()
			 .log().all();
		}

	}


