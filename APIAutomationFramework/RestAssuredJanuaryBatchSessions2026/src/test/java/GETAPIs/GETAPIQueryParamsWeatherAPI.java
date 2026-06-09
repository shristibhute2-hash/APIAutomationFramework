package GETAPIs;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class GETAPIQueryParamsWeatherAPI {
	
	RequestSpecification request;
	
	@BeforeTest
	public void commonGETWeatherAPIData()
	{
		RestAssured.baseURI="http://api.weatherapi.com";
		
		request= RestAssured.given().log().all();
		
		request.header("key","131b79df86c5487a9cf121754251308");
		
	}
	
	@Test
	public void getWeatherInfoUsingQueryParams()
	{

		// We need to add the query Params ALSO :
		
		request.queryParam("q","London");
		request.queryParam("aqi","no");
		
		Response res=request.get("/v1/current.json");
		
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
	
	@Test
	public void getWeatherInfoUsingQueryParams_With_Hash_Maps()
	{
		// We need to add the query Params ALSO :
		
		Map<String, String> queryMap=new HashMap<String, String>();
		
		queryMap.put("q","London");
		queryMap.put("aqi","no");
		
		request.queryParams(queryMap);

		
		Response res=request.get("/v1/current.json");
		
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
