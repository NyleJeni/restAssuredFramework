package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.endPointMethods;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTest 
{
	
	
    @Test(priority=1, dataProvider="Data", dataProviderClass=DataProviders.class)
	public void postUserByDatadriven(String userId, String userName, String fname, String lname, String email,String pwd,String ph)
	{
		User userPayload= new User();
		
		userPayload.setId(Integer.parseInt(userId));
		userPayload.setUsername(userName);
		userPayload.setFirstName(fname);
		userPayload.setLastName(lname);
		userPayload.setEmail(email);
		userPayload.setPassword(pwd);
		userPayload.setPhone(ph);
		
		
		Response res = endPointMethods.createUserEndpoint(userPayload);
		Assert.assertEquals(res.getStatusCode(), 200);
		
	}
	
    @Test(priority=2, dataProvider="UserNames", dataProviderClass=DataProviders.class)
    public void deleteUser(String userName)
    {
    	
    	Response res = endPointMethods.deleteUser(userName);
		Assert.assertEquals(res.getStatusCode(), 200);
    	
    }
	
}
