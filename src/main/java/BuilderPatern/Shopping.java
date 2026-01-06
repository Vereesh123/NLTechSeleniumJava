package BuilderPatern;

public class Shopping {
	
	public Shopping doLogin() {
		System.out.println("Login into account");
		return new Shopping(); // Current class object using return. //2nd type of calling.
		
	}
	
	public Shopping search(String product) {
		System.out.println("Searching the prodcut:" +product);
		//return new Shopping();
		return this;
	}
     public Shopping addToCart(String productName) {
    	 System.out.println("Adding to the cart:" +productName);
    	 //return new Shopping();
    	 return this;
     }
     public Shopping makePayments(String upi) {
    	 System.out.println("Doing payments via Upi:" +upi);
    	 //return new Shopping();
    	 return this;
     }
     
     public Shopping generateOrder() {
    	 System.out.println("Order Generated: Order is:" +12345 );
    	 //return new Shopping();
    	 return this;
     }
     
     public void logOut() {
    	 System.out.println("Logging out into the account");
    	// return new Shopping(); // As last method we have no use this.
		
     }
     ////Solution: return current class Object in every method.
}
