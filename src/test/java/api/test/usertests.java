package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.userendpoints;
import api.payload.user;
import io.restassured.response.Response;

public class usertests {
	
	public Logger logger;//to get log4j reports added this Logger in this class file
	
	
	Faker faker;
	user userpayload;
	String currentUsername;
	
	@BeforeClass
	void setupdata()
	{
		faker = new Faker();
		userpayload = new user();
		
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5, 10));
		userpayload.setPhone(faker.phoneNumber().cellPhone());
		
		currentUsername = userpayload.getUsername();
		logger = LogManager.getLogger(this.getClass());
	}
	
	@Test(priority=1)
	void testpostuser()
	{
		logger.info("******Creating User*****");
		Response res = userendpoints.createuser(userpayload);
		res.then()
		.log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("******Created User*****");
		
	}
	
	@Test(priority=2)
	void testGetuserByname() throws InterruptedException
	{
		Thread.sleep(2000);
		logger.info("******Reading User information*****");
		Response res = userendpoints.readuser(currentUsername);
		res.then()
		.log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("******User information displayed*****");
		
	}

	@Test(priority =3)
	void test_update_user_name() throws InterruptedException
	{
		Thread.sleep(1000);
		logger.info("******Updating User information*****");
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		
		Response res = userendpoints.updateuser(currentUsername, userpayload);
		res.then()
		.log().all()
		.statusCode(200);
		Assert.assertEquals(res.getStatusCode(), 200);
		
		Response responseafterupdate = userendpoints.readuser(currentUsername);
		responseafterupdate.then()
		.log().all();
		Assert.assertEquals(responseafterupdate.getStatusCode(), 200);
		Assert.assertEquals(responseafterupdate.jsonPath().get("firstName"), userpayload.getFirstName());
		logger.info("******User information Updated*****");
		
	}
	
	
	@Test(priority =4)
	void testdeleteuser_by_name() throws InterruptedException
	{
	Thread.sleep(1000);
	logger.info("******User information Deleting*****");
	Response res=userendpoints.deleteuser(currentUsername);
	res.then()
	.log().all();
	Assert.assertEquals(res.getStatusCode(), 200);
	}
	
}
