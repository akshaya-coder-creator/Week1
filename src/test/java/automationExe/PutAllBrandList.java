package automationExe;
import io.restassured.RestAssured;
public class PutAllBrandList {
	public static class putAllBrandList {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
	      //pre-conditions
			RestAssured.given()
			
			
			
			//HTTP methods
			.when()
			 .put("https://automationexercise.com/api/brandsList")
			
			//Response
			 .then()
			 .log().all();
		}

	}

}
