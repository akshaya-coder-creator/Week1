package requestchaining;
import org.testng.annotations.Test;

import io.restassured.RestAssured;

import io.restassured.response.Response;
public class Getninzarequestchaining {

	@Test
	public void getninzaproj()
	{
		Response response=RestAssured.given()
		
		
		.when()
		 .get("http://49.249.28.218:8091/project/{projectId}");
		 
		 String project_id=response.jsonPath().getString("projectId");
	      System.out.println("The project id is ---->"+project_id);
	}
	}


