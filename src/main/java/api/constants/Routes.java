package api.constants;

import api.utilities.ConfigReader;

public class Routes {
	
	
	public static  String base_Uri= ConfigReader.getProperty("base_Url");
	
	public static String addCart= base_Uri+"api/cart/add";
	public static	String getCart= base_Uri+"api/cart/products";
	public static String login = base_Uri+"api/login";
	public static String updateCart = base_Uri +"api/cart/edit";
	public static String deleteCart = base_Uri +"api/cart/remove";
	
	public static String apiUsername= ConfigReader.getProperty("api_username");
	public static String apiToken = ConfigReader.getProperty("api_key");
	
	
	
	

}
