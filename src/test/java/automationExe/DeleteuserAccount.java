package automationExe;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
public class DeleteuserAccount {
		@Test
		public void deleteaccusingparam()
		{
			RestAssured.given()
			.formParam("email","rosy@123")
			.formParam("password","rose")
			
			.when()
			 .delete("https://automationexercise.com/api/deleteAccount")
			 
			 .then()
			 .log().all();
		}

	}


