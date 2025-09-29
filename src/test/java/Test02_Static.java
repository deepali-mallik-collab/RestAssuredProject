import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class Test02_Static {

	@Test
	void test_02() {

		given()
		.get("https://reqres.in/api/users?page=1")
		.then()
		.statusCode(200)
		.body("data.id[0]", equalTo(1));

	}

}
