package exceptionHandling;

public class FinallyConcept {
	
	//1. Whenever your handling the exceptions, finally block along with your exception printed.
    //2. But we dont have exception, also finally block will always always be executed.
	//3. Can you write finally block without catch block>? Yes.
	 //4.   But if i am getting an exception who will handle it?
	//5. Can you write finally without try? NOO.
	
	//NOTE: Finally block will always be executed.
	// IMP: You can have finally block without a catch block , but catch block always should be there to handle the exception.
	
	public static int test() {
		
		try {
			int i= 9/0; 
			return 60; //2nd: returning in the try also.
			}
		catch(ArithmeticException e) {
			e.printStackTrace();
			return 70;  //Last Topic: add return 
		}
		finally {
			System.exit(1);
			System.out.println("I am the finally Block");
			return 80; // If you have return also? It overrides the catch block return statement. and printed 80.
		}
		//System.out.println("Hello Selenium");
		//return 80;
		
		// Its return 70, or it is return 80?
 
	}
	
	
     public static void main(String[] args) {
	int value=	test();
	System.out.println(value); //It override the method return statement with this catch block return statement.
		

	
	//Is there any way to block the finally statement? Yes.
}
}
