package GETAPIs;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GETAPIRequestTest {

	
// I will be teaching you the Rest Assured with both NON-BDD style and BDD style :
	
	@Test
	public void getAllUsersAPITest()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		RequestSpecification request=RestAssured.given().log().all();
		
		
		Response res=request.get("/users");
		
		// status code :
		
		int statusCode=res.statusCode();
		
		System.out.println("Status code is : "+statusCode);
		
		// Assertions using testNG :
		
		Assert.assertEquals(statusCode, 200);
		
		// Status message :
		
		String statusMessage=res.statusLine();
		
		System.out.println("Status Message : "+statusMessage);
		
		// Fetch the entire response body:
		
		//res.prettyPrint(); // one way
		
		System.out.println(res.asString());
		
		//Fetch the response headers:
		
		String contentheader=res.header("Content-Type");
		
		System.out.println("Printing the Resppnse header:" +contentheader);
		
		// Fetch all the response headers :
		
		Headers head=res.headers();
		
		System.out.println("All the headers are : "+head);
		
	}
	
	
}
