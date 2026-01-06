package exceptionHandling;
 
public class Testing {   //4thConcept: RuntimeExceptions using throws: in methods.
	String name;
	public void m1() throws ArithmeticException {
		System.out.println("M1 method");
		m2();
	}
	public void m2() throws ArithmeticException{
		System.out.println("m2 method");
		m3();  //M2 is calling m3 , getting an "ArithmeticException".
	}
	public void m3() throws ArithmeticException, NullPointerException {
		System.out.println("m3 method");
//		try {
		int i= 9/0;
//		}
//		catch(ArithmeticException e) {
//			e.printStackTrace();
//		}
		
		Testing t = new Testing();
		t = null;
		t.name = "vereesh";
	}
	
	public static void main(String[] args) throws ArithmeticException {  //Throws is from just throwing the exception from one place to another place.
		  
		Testing test = new Testing();
		  try {
		test.m1();  //for that we use to call try &Catch block; but in main method not recommended.
		  }
		  catch(ArithmeticException e) {  // Now it is handled perfectly.
		     e.printStackTrace();
		          }
		  
		  System.out.println("Hello Selenium");

	}
	
	//NOTE: Can we throws multiple exceptions?:Yes
	 // 1. Throws keyword defined at the method signature level.
	  //2. Throws keword directly, throwing the exception directly with the help of className like "ArithmeticException".
	  //3. Throws keyword majorly for compileTime Exceptions.

}
