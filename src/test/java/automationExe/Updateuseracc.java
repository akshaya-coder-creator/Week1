package automationExe;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
public class Updateuseracc {

		@Test
	public void updateuseraccusingparam() {
			RestAssured.given()
			.formParam("name","pinky")
			.formParam("email","rosy@123")
			.formParam("password","rose")
			.formParam("title","Miss")
			.formParam("birth_date","30")
			.formParam("birth_month","July")
			.formParam("birth_year","2005")
			.formParam("firstname","pinky")
			.formParam("lastname","T")
			.formParam("company","amazon")
			.formParam("address1","west kolathur")
			.formParam("address2","kovil street")
			.formParam("country","India")
			.formParam("zipcode","600013")
			.formParam("state","Tamilnadu")
			.formParam("city","Chennai")
			.formParam("mobile_number","9876543219")
			
			
			.when()
			 .put("https://automationexercise.com/api/updateAccount")
			 
			 .then()
			   .log().all();
	}
	}


