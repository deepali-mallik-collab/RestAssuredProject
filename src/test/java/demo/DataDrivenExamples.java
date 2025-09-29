package demo;
import static io.restassured.RestAssured.*;

import org.json.simple.JSONObject;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class DataDrivenExamples extends DataProvidersForTests{



//	@Test(dataProvider = "DataForPost" )
	public void test_postusers(String firstName, String lastName, String role, int subjectId) {


		JSONObject request = new JSONObject();
		request.put("firstName", firstName);
		request.put("lastName", lastName);
		request.put("role", role);
		request.put("subjectId", subjectId);

		baseURI ="http://localhost:3000/";
		given()
		.header("Content-Type", "application/json")
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.post("/users")
		.then()
		.statusCode(201)
		.log().all();

	}
	
	
//	@Test(dataProvider = "DeleteData")
	public void test_deleteusers(String userId) {
		baseURI ="http://localhost:3000/";
		
		when()
		.delete("/users/"+userId)
		.then()
		.statusCode(200);
	}
	
	@Test
	@Parameters({"userId"})
	public void test_deleteuserscopy(String userId) {
		
		System.out.println("Value for userId is : "+userId);
		baseURI ="http://localhost:3000/";
		
		when()
		.delete("/users/"+userId)
		.then()
		.statusCode(404);
	}

}
