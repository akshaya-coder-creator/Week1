package week1_RestAssured_CRUD;
import io.restassured.RestAssured;
public class DeleteProject {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
	//pre conditions
			RestAssured.given()
			//HTTP METHODS
			.when()
			.delete("http://49.249.28.218:8091/project/NH_PROJ_2193")
			//RESPONSE
			.then()
			.log().all();
		}

	}

