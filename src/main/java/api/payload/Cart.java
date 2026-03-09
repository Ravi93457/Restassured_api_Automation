package api.payload;

public class Cart {
	int productId ;
	int quantity ;
	public  static int cart_id;
	public static int getCart_id() {
		return cart_id;
	}
	public static void setCart_id(int cart_id) {
		Cart.cart_id = cart_id;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
}
