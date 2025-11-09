package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.user;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

//Created for perform CREATE, READ, UPDATE and DELETE requests the user api 
public class userendpoints {
	
	//CREATE
	public static Response createuser(user payload)//user is payload class and payload is variable
	{
		
		Response res = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(payload)//method level parameter variable
				.when()
				.post(routes.post_url);
		return res;
	}
	

	//READ
	public static Response readuser(String userName)//userName get from createuser method
	{
		Response res = given()
				.pathParam("username", userName)
				.when()
				.get(routes.get_url);
		return res;
	}
	
	//UPDATE
	public static Response updateuser(String userName, user payload)//Sting userName is from create method and user-payload calss and payload is a variable
	{
		Response res=given()
			.contentType(ContentType.JSON)
			.accept(ContentType.JSON)
			.body(payload)
			.pathParam("username", userName)
			.when()
			.put(routes.update_url);
	return res;	
	}

	//DELETE
	public static Response deleteuser(String userName)
	{
		Response res =given()
				.pathParam("username", userName)
				.when()
				.delete(routes.delete_url);
		
		return res;
	}
}
