package week1_RestAssured_CRUD;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class createproduct {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			RestAssured.given()
		    .contentType(ContentType.JSON)
		    .body("{\n" +
		            "  \"createdBy\": \"Akshaya_109\",\n" +
		            "  \"projectName\": \"ninza_projectt\",\n" +
		            "  \"status\": \"Ongoing\",\n" +
		            "  \"teamSize\": 0\n" +
		            "}")

		// HTTP Method
		.when()
		    .post("http://49.249.28.218:8091/addProject")

		// Response Validation
		.then()
		    .statusCode(201)
		    .log().all();
		}

	}


