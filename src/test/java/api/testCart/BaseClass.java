package api.testCart;

import org.testng.annotations.AfterClass;

import org.testng.annotations.BeforeClass;

import api.payload.Cart;

public class BaseClass {

	public Cart payload ;
	
	
	
	
	@BeforeClass
	void setup() {
		payload = new Cart();
		payload.setProductId(40);
		payload.setQuantity(2);
		
		
	}

	@AfterClass
	void tearDown() {
		System.out.println("Api Testing Finished...");
		
	}
}
