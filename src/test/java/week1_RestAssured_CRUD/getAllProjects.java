package week1_RestAssured_CRUD;
import io.restassured.RestAssured;
public class getAllProjects {


		public static void main(String[] args) {
			// TODO Auto-generated method stub
	          //pre conditions
			RestAssured.given()
			//HTTP METHODS
			.when()
			   .get("http://49.249.28.218:8091/Projects")
	           //RESPONSE
			   .then()
			   .log().all();
		}
	}


