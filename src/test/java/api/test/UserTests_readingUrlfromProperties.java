package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.endPointMethods_ReadingUrlfromProperties;
import api.payload.User;
import io.restassured.response.Response;

public class UserTests_readingUrlfromProperties 
{
	Faker faker;
	User userPayload;
	
	Logger logger;
	
	@BeforeClass
	public void setUp()
	{
		faker=new Faker();
		userPayload = new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		
		//logs
		
		logger= LogManager.getLogger(this.getClass());
	}
	
	
	
	
	@Test(priority=1)
	public void createUser()
	{
		
		logger.info(" ********* Creating a User *********** ");
		Response res= endPointMethods_ReadingUrlfromProperties.createUserEndpoint (userPayload);
		res.then().log().all();
		
		Assert.assertEquals(res.getStatusCode(), 200);
		
		logger.info(" ********* User Creation Successful *********** ");
	}

	@Test(priority=2)
	public void getUser()
	{
		
		logger.info(" ********* Retrieving a user *********** ");
		Response res= endPointMethods_ReadingUrlfromProperties.getUserendPoint (this.userPayload.getUsername());
		res.then().log().all();
		
		Assert.assertEquals(res.getStatusCode(), 200);
		
		logger.info(" ********* Retrieved Successfully *********** ");
	}
	
	@Test(priority=3)
	public void UpdatingUser()
	{
		logger.info(" ********* Updation of a user *********** ");
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		Response res= endPointMethods_ReadingUrlfromProperties.updateUser (this.userPayload.getUsername(), userPayload);
		res.then().log().body();
		
		
		Assert.assertEquals(res.getStatusCode(), 200);
		
		logger.info(" ********* User Updation Successful *********** ");
	}
	@Test(priority=4)
	public void deleteUser()
	{
		
		logger.info(" ********* Deleting a User *********** ");
		
		Response res= endPointMethods_ReadingUrlfromProperties.deleteUser (this.userPayload.getUsername());
		Assert.assertEquals(res.getStatusCode(), 200);
		
		logger.info(" ********* User Deletion Successful *********** ");
	}
}
