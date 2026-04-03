package automationExe;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
public class CreateAccount {
	
	
		@Test
		public void createAcc()
		{
			RestAssured.given()
			.formParam("name","rosy")
			.formParam("email","rosie@123")
			.formParam("password","rosie")
			.formParam("title","Miss")
			.formParam("birth_date","22")
			.formParam("birth_month","May")
			.formParam("birth_year","2000")
			.formParam("firstname","rosy")
			.formParam("lastname","T")
			.formParam("company","Tata")
			.formParam("address1","kolathur")
			.formParam("address2","kovil street")
			.formParam("country","India")
			.formParam("zipcode","600043")
			.formParam("state","Tamilnadu")
			.formParam("city","Chennai")
			.formParam("mobile_number","9876543210")
			
			.when()
			 .post("https://automationexercise.com/api/createAccount")
			 
			.then()
			 .log().all();
		}

	}


