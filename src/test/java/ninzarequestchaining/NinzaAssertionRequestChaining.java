package ninzarequestchaining;

import java.io.File;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class NinzaAssertionRequestChaining {
	public class ApiChainingForNinza {
	    
	    // Global variable to share the ID across all test methods
	    String project_Id;

	    @Test(priority = 1)
	    public void createProject() {
	        // Path to your JSON file
	        File json_file = new File("./src/test/resources/creatProject_Data.json");
	        
	        Response response = RestAssured.given()
	            .contentType(ContentType.JSON)
	            .body(json_file)
	        .when()
	            .post("http://49.249.28.218:8091/addProject");
	      
	        // Extracting the ID from the response
	        project_Id = response.jsonPath().getString("projectId");
	        System.out.println("1. CREATED ID: " + project_Id);
	        
	        // Asserting that the creation was successful
	        response.then().statusCode(201);
	    }

	    @Test(priority = 2, dependsOnMethods = "createProject")
	    public void getProject() {
	        System.out.println("2. FETCHING ID: " + project_Id);
	        
	        Response response = RestAssured.given()
	        .when()
	            .get("http://49.249.28.218:8091/project/" + project_Id);
	            
	        System.out.println("2. GET RESPONSE: " + response.asString());
	        response.then().statusCode(200);
	    }

	    @Test(priority = 3, dependsOnMethods = "getProject")
	    public void updateProject() {
	        // Simple JSON body without timestamps
	        String updateBody = "{\"projectName\": \"Updated_Ninza_Project\", \"status\": \"Ongoing\"}";

	        Response response = RestAssured.given()
	            .contentType(ContentType.JSON)
	            .body(updateBody)
	        .when()
	            .put("http://49.249.28.218:8091/project/" + project_Id);
	            
	        System.out.println("3. UPDATED ID: " + project_Id);
	        response.then().statusCode(200);
	    }

	    @Test(priority = 4, dependsOnMethods = "updateProject")
	    public void deleteProject() {
	        Response response = RestAssured.given()
	        .when()
	            .delete("http://49.249.28.218:8091/project/" + project_Id);
	            
	        System.out.println("4. DELETED ID: " + project_Id);
	        
	        // Note: Some APIs return 204 (No Content) or 200 (OK) for deletes
	        response.then().statusCode(204); 
	    }
	}
}
