package week1_RestAssured_CRUD;
import io.restassured.RestAssured;
public class getSingleProject {
		public static void main(String[] args) {
			// TODO Auto-generated method stub
	       //pre conditions
			RestAssured.given()
			//HTTP METHODS
			.when()
			 .get("http://49.249.28.218:8091/Project/NH_PROJ_2193")
			 //RESPONSE
			 .then()
			  .log().all();
		}
	}
