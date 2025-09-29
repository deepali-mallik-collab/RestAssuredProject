import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class APIExamples {
	
	@Test
	public void test_getusers() {
		
		baseURI = "http://localhost:3000/";
		given()
		.get("/users")
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	@Test
	public void test_getsubjects() {
		
		baseURI ="http://localhost:3000/";
		given()
		.param("name", "Automation")
		.get("/subjects")
		.then()
		.statusCode(200)
		.log().all();
	}
	
	@Test
	public void test_postusers() {
		
		JSONObject request = new JSONObject();
		request.put("firstName", "Ridhi");
		request.put("lastName", "Jackson");
		request.put("role", "Software Engineer");
		request.put("subjectId", 2);
		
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
	
	@Test
	public void test_patchusers() {
		
		JSONObject request = new JSONObject();
		request.put("lastName", "Das");
		
		baseURI ="http://localhost:3000/";
		given()
		.header("Content-Type", "application/json")
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.patch("/users/295a")
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	@Test
	public void test_putusers() {
		
		JSONObject request = new JSONObject();
		request.put("firstName", "Katy");
		request.put("lastName", "Perry");
		request.put("role", "Software Engineer");
		request.put("subjectId", 2);
		
		baseURI ="http://localhost:3000/";
		given()
		.header("Content-Type", "application/json")
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.put("/users/0429")
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	@Test
	public void test_deleteusers() {
		baseURI ="http://localhost:3000/";
		
		when()
		.delete("/users/ffa6")
		.then()
		.statusCode(404);
	}

}
