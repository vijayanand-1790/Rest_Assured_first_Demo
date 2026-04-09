package restAssured;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

public class ReqRes_API {

	String token = "reqres_c9fde0f3f99d4f879ea9d489bc064d40";

	//To get user :
	
	@Test(priority = 1)
	public void getUser() {
		given()
			.headers("x-api-key", token)
		.when()
			.get("https://reqres.in/api/users/2")
		.then().
			log().all().statusCode(200);
	}
	
	//To create user (Login) :

	@Test(priority = 2)
	public void createUser() {
		
		HashMap<String, String> postData = new HashMap<String, String>();
		postData.put("email", "eve.holt@reqres.in");
		postData.put("password", "cityslicka");
		
		given()
			.headers("x-api-key", token)
			.headers("Content-Type", "application/json")
			.body(postData)
		.when()
			.post("https://reqres.in/api/login")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	//To update user :

	@Test(priority = 3)
	public void updateUser() {
		
		HashMap<String, String> upUser = new HashMap<>();
		upUser.put("name", "morpheus");
		upUser.put("job", "zion resident");
		
		given()
			.headers("x-api-key", token)
			.headers("Content-Type", "application/json")
			.body(upUser)
			
		.when()
			.put("https://reqres.in/api/users/2")
		.then()
			.log().all()
			.statusCode(200);
	}
	
	//To delete the user :
	
	@Test(priority = 4)
	public void deleteUser() {
		given()
			.headers("x-api-key", token)
			.headers("Content-Type", "application/json")	
		.when()
			.delete("https://reqres.in/api/users/2")
		.then()
			.statusCode(204)
		;
	}
}