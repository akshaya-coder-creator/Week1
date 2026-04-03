package automationExe;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
public class Verifywithvalidusingparam {
		@Test
		public void withvalid()
		{
			RestAssured.given()
			
			.formParam("email","rosie@123")
			.formParam("password","rosie")
			.when()
			.post("https://automationexercise.com/api/verifyLogin")
			
			.then()
			.log().all();
			
		}
	}


