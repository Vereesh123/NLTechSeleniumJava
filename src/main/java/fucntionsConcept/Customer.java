package fucntionsConcept;

import java.util.ArrayList;

public class Customer {
	    //Requirement: return list of all products from amazon based on the customer name:
	     //first write void thing, then change it to datatype based on it.
	
	
	    public ArrayList<Object> getProductList(String name) {
	    	System.out.println("Customer name is:" +name);
	    	ArrayList<Object> productList= new ArrayList<Object>();
	    	if(name.equals("jhon")) {
	    		productList.add("Imac");
	    		productList.add("Iphone");
	    		productList.add("Ipods");
	    		productList.add("Ipads");
	    		productList.add(40000);
	    		productList.add(20);
	    		productList.add(23.345f);
	    		
	    	}
	    	else if(name.equals("vereesh")) {
	    		productList.add("mobilephone");
	    		productList.add("mobiles");
	    		productList.add("airpods");
	    		
	    	}
	    	else if(name.equals("akhila")) {
	    		productList.add("rings");
	    		productList.add("clothes");
	    		productList.add("shoes");
	    		
	    	}
	    	else if(name.equals("praveen")) {
	    		productList.add("phones");
	    		productList.add("airphones");
	    		productList.add("pods");
	    		
	    	}
	    	else {
	    		System.out.println("Customet is INVALID");
	    	}
	    	return productList;
	    }

	public static void main(String[] args) {
		Customer cu = new Customer();
		ArrayList<Object> products= cu.getProductList("jhon");
		System.out.println(products);
		

	}

}
