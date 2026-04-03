package week1_RestAssured_CRUD;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
public class UpdateProject {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
	         //pre conditions
			RestAssured.given()
			.contentType(ContentType.JSON)
			 .body("{\n" +
			            "  \"createdBy\": \"Deepssss_124\",\n" +
			            "  \"projectName\": \"ninza_project\",\n" +
			            "  \"status\": \"Completed\",\n" +
			            "  \"teamSize\": 0\n" +
			            "}")
			
			//HTTP METHODS
			.when()
			.put("http://49.249.28.218:8091/project/NH_PROJ_2193")
			//RESPONSE
			.then()
			.log().all();
		}

	}



