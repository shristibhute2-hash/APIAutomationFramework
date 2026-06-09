package GETAPIs;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

import java.util.List;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class GetAPITestWithBDD {
	
	// Using fakestore API for demo :
	
	@Test
	public void getAllUsersFakestore()
	{
		given()
		 .when().get("https://fakestoreapi.com/users")
		  .then()
		     .assertThat()
		       .statusCode(200)
		         .and()
		           .assertThat()
		             .contentType(ContentType.JSON)
		               .and() 
		                 .assertThat()
		                   .header("Connection", "keep-alive");
	
	}
	
	@Test
	public void getAllProductsFakestore()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		given().log().all()
		  .when()
		    .get("/products")
		      .then().log().all()
		        .assertThat()
		          .statusCode(200)
		          .contentType(ContentType.JSON)
	               .and() 
	                 .assertThat()
	                   .header("cf-cache-status", "DYNAMIC");
		
	
	}
	
	@Test
	public void getAllProducts_WithMatchers()
	{
      RestAssured.baseURI="https://fakestoreapi.com";
		
		given().log().all()
		  .when()
		    .get("/products")
		      .then().log().all()
		        .assertThat()
		          .statusCode(200)
		          .contentType(ContentType.JSON)
		           .and()
		             .body("$.size()", equalTo(21))  // assertions are coming from hamcrest
		               .and()
		                 .body("id",is(notNullValue()))
		                   .and()
		                     .body("title", hasItem("Mens Casual Slim Fit"));
	            
	}
	
	@Test
	public void getAllUsersTest()
	{
		RestAssured.baseURI="https://gorest.co.in";
		
		given().log().all()
		  .header("Authorization","Bearer 1bdf78bba0bfb4984178221bd3a56c17d32e471d159c466ccc57b3eccbf27b22")
		    .when()
		    .get("/public/v2/users/")
		      .then().log().all()
		        .assertThat()
		          .statusCode(500)
		            .and()
		              .body("$.size()",equalTo(10));
		
		
		
	}
	
	@Test
	public void getAllProductsTestWithQueryParams()
	{
      RestAssured.baseURI="https://fakestoreapi.com";
		
		given().log().all()
		  .queryParam("limit",5)
		  .when()
		    .get("/products")
		      .then().log().all()
		        .assertThat()
		          .statusCode(200)
		          .contentType(ContentType.JSON)
		           .and() .body("$.size()", equalTo(5));
		
		
	}
	
// How to extract the response form Json Object and Arrays :
	
	@Test
	public void getAllProductsTestWith_ExtractBodyResponse()
	{
      RestAssured.baseURI="https://fakestoreapi.com";
		
		Response res=given().log().all()
		  .queryParam("limit",5)
		  .when()
		    .get("/products");
		      
		JsonPath js=res.jsonPath();
		
		int firstProductId=js.getInt("[0].id");
		
		System.out.println("First Product id is: "+firstProductId);
		
		String firstProductTitle=js.getString("[0].title");
		
		System.out.println("First Product Title is: "+firstProductTitle);

		float rate=js.getFloat("[0].rating.rate");
		int count=js.getInt("[0].rating.count");
		
		System.out.println("Rating rate is : "+rate + ": "+"Rating count is : "+count);
	
	}
	

	@Test
	public void getAllProductsTestWith_ExtractBodyResponse_EntireJsonArray()
	{
      RestAssured.baseURI="https://fakestoreapi.com";
		
		Response res=given().log().all()
		  .queryParam("limit",5)
		  .when()
		    .get("/products");
		      
		JsonPath js=res.jsonPath();
		
		List<Integer> listIds=js.getList("id");
		List<String> listTitle=js.getList("title");
		List<Double> listPrice=js.getList("price");
		List<String> listDescription=js.getList("description");
		List<Float> listRatingRate=js.getList("rating.rate");
		List<Integer> listRatingCount=js.getList("rating.count");
		
		//1st way of prinitng the entire list :
		
//		System.out.println("All ids are : "+listIds);
//		
//		System.out.println("All Ttitles are : "+listTitle);
//	
//		System.out.println("All Price are : "+listPrice);
//		
//		System.out.println("All Descrptions are : "+listDescription);
//		
//		System.out.println("All Ratings rates are : "+listRatingRate);
//		
//		System.out.println("All Ratings count are : "+listRatingCount);
		
	
		for(int i=0; i<listIds.size(); i++) // 0 to <5 0, 1, 2, 3, 4
		{
			int id=listIds.get(i);
			String title=listTitle.get(i);
			Float rate=listRatingRate.get(i);
			int count=listRatingCount.get(i);
			
	System.out.println("Id is : "+id + ":" +"Title is : "+title + ": "+"Rating Rate is : "+rate);
			
		}
		

}


}