package api.EndPoint;

import api.constants.Routes;
import api.payload.Cart;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
public class CartEndPoints {
	
	
	 public static String apiToken ;
public 	static String ocSessId;
	
	
	
	
	
	

	public static String getAuthToken() {
		
		
		if(apiToken==null) {
			Response res= given()

					.contentType("application/x-www-form-urlencoded")
					.formParam("username",Routes.apiUsername)
					.formParam("key",Routes.apiToken )
					.when()
					.post(Routes.login);
					
					
						apiToken= res.jsonPath().getString("api_token");
						ocSessId = res.getCookie("OCSESSID");
						 System.out.println("Token: " + apiToken);
						   System.out.println("OCSESSID: " + ocSessId);
					       
				
		}
		return apiToken;
		
		
	}

	
	
	public static Response addToCart(Cart payload) {
		String token=  getAuthToken();
	 
	
		Response res= given()
				.cookie("OCSESSID", ocSessId)
				.queryParam("api_token", token)
				 .formParam("product_id", payload.getProductId())
			        .formParam("quantity", payload.getQuantity())
			        .contentType("application/x-www-form-urlencoded")
				.when()
				.post(Routes.addCart);
		
		return res;
				
		
	}
	
	public static Response getCart(Cart payload) {
		String token =  getAuthToken();
	Response res=	given()
			.cookie("OCSESSID", ocSessId) 
		.queryParam("api_token", token)
		
	        .contentType("application/x-www-form-urlencoded")
		.when()
		.get(Routes.getCart);
	return res;
	}
	
	public static Response updateCart(Cart payload) {
		int cart_id= Cart.getCart_id();
		String token =  getAuthToken();
		Response res = given()
				.cookie("OCSESSID", ocSessId)
				.queryParam("api_token", token)
				.formParam("key", cart_id )
				.formParam("quantity", payload.getQuantity())
				.contentType("application/x-www-form-urlencoded")
				.when()
				.post(Routes.updateCart);
		return res;
				
	}
	
	public static Response deleteCart() {
		int cart_id = Cart.getCart_id();
		String token = getAuthToken();
		Response res = given()
				.queryParam("api_token", token)
				.formParam("key", cart_id)
				.when()
				.post(Routes.deleteCart);
	         	return res;
				
	}
	
	
	

}
