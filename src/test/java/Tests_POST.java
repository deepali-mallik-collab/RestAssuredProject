import java.util.HashMap;
import java.util.Map;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class Tests_POST {
	
	@Test
	public void test_1_post() {
		//Put a key,value in a Map and then convert to JSON object
//		Map<String, Object> map = new HashMap<String, Object>();
////		map.put("\"name\"", "Deepali");
//		map.put("name", "Deepali");
//		map.put("job", "QA");
		
//		System.out.println(map);
		
			
//		JSONObject request = new JSONObject(map);
		
		//Directly create a JSON object 
		JSONObject request = new JSONObject();
		request.put("name", "Deepali");
		request.put("job", "SDET");
		System.out.println(request);
		System.out.println(request.toJSONString());
		
		given()
		.header("Content-Type", "application/json")
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.post("http://reqres.in/api/users")
		.then()
		.statusCode(201);
	}
	
	
	@Test
	public void test_2_put() {
		JSONObject request = new JSONObject();
		request.put("name", "Deepali");
		request.put("job", "SDET");
		System.out.println(request);
		System.out.println(request.toJSONString());
		
		given()	
		.header("Content-Type", "application/json")
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.put("https://reqres.in/api/users/2")
		.then()
		.statusCode(200)
		.log().all();
	}

	@Test
	public void test_3_patch() {
		JSONObject request = new JSONObject();
		request.put("name", "Deepali");
		request.put("job", "SDET");
		System.out.println(request);
		System.out.println(request.toJSONString());
		
		given()	
		.header("Content-Type", "application/json")
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(request.toJSONString())
		.when()
		.patch("https://reqres.in/api/users/2")
		.then()
		.statusCode(200)
		.log().all();
	}
	
	@Test
	public void test_4_delete() {
		

		when()
		.delete("https://reqres.in/api/users/2")
		.then()
		.statusCode(204)
		.log().all();
	}
}
