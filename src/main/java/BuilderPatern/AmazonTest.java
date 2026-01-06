package BuilderPatern;

public class AmazonTest {

	public static void main(String[] args) {
		Shopping shop = new Shopping();
//		shop.doLogin();  // 1st : Type of calling: again & again calling methods with the help of reference variable.
//		shop.search("Imac");
//		shop.addToCart("Imac");
//		shop.makePayments("vereesh@upi");
//		shop.generateOrder();
//		shop.logOut();
		
		//so for that can i return current class object for all the methods?
		 // how to create a current class object within the method?

		 //shop.doLogin().;;//from this methods i can call any methods!!
		  //but from addtoCall we can call anything=> NO
		//Solution: return current class Object in every method.
	//2nd Type::
		
		 shop.doLogin() //Every method inside this returning current class object.
		.search("Samsung")
		.addToCart("samsung")
		.makePayments("vereesh@upi")
		.generateOrder()
		.logOut();
		 
		 //But Builder Patern still not optimized, why because object using again & agian; These are no reference objects.
		//Multiple objects are created.
		 //Now what can we do?
		 
		 //3rd use case:Using "this" keyword.
		 
		// NOTE: This is the more optimized way to call all the methods:
		 
	}

}
