package api.testCart;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.EndPoint.CartEndPoints;
import api.payload.Cart;
import io.restassured.response.Response;

public class Cart_Test  extends BaseClass{
	
	
	int cart_id ;
	@Test(priority=1)
	void test_getAuthToken() {
		String response = CartEndPoints.getAuthToken();
		System.out.println(response);
		Assert.assertNotNull(CartEndPoints.apiToken); 
		Assert.assertTrue(CartEndPoints.ocSessId != null); 
		
		
		
		
	}
	@Test(priority=2, dependsOnMethods = "test_getAuthToken")
	void test_addToCart() {
		Response res = CartEndPoints.addToCart(payload);

		 
	Assert.assertEquals(res.statusCode(), 200);
		 Assert.assertEquals(res.jsonPath().getString("success"), "Success: You have modified your shopping cart!"); 
	}
	@Test(priority=3 , dependsOnMethods="test_addToCart")
	void test_getCart() {
		Response res = CartEndPoints.getCart(payload);
		Assert.assertEquals(res.statusCode(), 200);
		Assert.assertEquals(res.jsonPath().getInt("products[0].product_id"), 40);
		Assert.assertEquals(res.jsonPath().getInt("products[0].quantity"), 2);    
		Assert.assertNotNull(res.jsonPath().getString("products[0].cart_id"));   
		Assert.assertEquals(res.jsonPath().getString("products[0].name"), "iPhone"); 
		cart_id = res.jsonPath().getInt("products[0].cart_id");
		System.out.println("Cart_ID id ===========>"+cart_id);
		Cart.setCart_id(cart_id);
	}
	@Test(priority= 4 , dependsOnMethods ="test_getCart")
	void test_updateCart(){
		payload.setQuantity(5);
		
		Response res = CartEndPoints.updateCart(payload);
		Assert.assertEquals(res.statusCode(), 200);
		Assert.assertEquals(res.jsonPath().getString("success"), "Success: You have modified your shopping cart!"); 
		
		
		
		
	}

	@Test(priority =5 , dependsOnMethods = "test_updateCart")
	void test_getUpdatedCart() {
		
		Response res = CartEndPoints.getCart(payload);
		Assert.assertEquals(res.statusCode(), 200);
		Assert.assertEquals(res.jsonPath().getString("products[0].quantity"), "5"); 
		Assert.assertEquals(res.jsonPath().getInt("products[0].product_id"), 40);  
		
		String updatedQty = res.jsonPath().getString("products[0].quantity");
		System.out.println("Updated Quantity: " + updatedQty);
		
		
	}
	@Test(priority= 6, dependsOnMethods="test_getUpdatedCart")
	void deleteCart() {
		Response res = CartEndPoints.deleteCart();
		Assert.assertEquals(res.statusCode(), 200);
		Assert.assertEquals(res.jsonPath().getString("success"), "Success: You have modified your shopping cart!"); // success message

		
		Response cartRes = CartEndPoints.getCart(payload);
		Assert.assertTrue(cartRes.jsonPath().getList("products").isEmpty()); 
	}
	
	
	

	
	
	
	
	

}
