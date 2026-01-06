package exceptionHandling;

 
//1st: Topic on Exceptions. Exceprion is an unexpected event, which when occur in your program.
// 1. Checked Exceptions: Occure at Compile time:
// 2. UnChecked Exceptions: Occure at RunTime:	  
	 
	
public class Employee {                 
	String name;
	public static void main(String[] args) {
	 System.out.println("A");
	 System.out.println("B");
	 System.out.println("c");
	 
	//Not a compile Time //Division is not possible by zero; so getting "ArithmeticException":=>RunTime
	//so for that you have to handle the exceptions:
	// There is only one way of Exception Handling: Only Try & Catch block:
	//Just put that entire code into Try block, whatever code is incorrect.
	// 1st Type:
//	 try {
//	 int a = 9/0; 
//	 System.out.println("Hello Selenium"); //Everthing inside the try block will be wasted.
//	 }
//	 catch (ArithmeticException e) {
//		 System.out.println("Arithmetic Exception might come");
//		 e.printStackTrace(); // By adding this" giving the Exact Exception".
//	 }
//	 System.out.println("Bye");
	 //Result: Your program will not terminate abnormally and the execution continues.
	 
	 System.out.println();
	 
	//2nd Type:
//		try {
//		 int a =9/3;  // Here no exception occured so printing the try block values.
//		 System.out.println("Hello Selenium");
//	 }
//	 
//	 catch(ArithmeticException e) {
//		 System.out.println("Arithmetic Exception might come");
//	 }
//	 System.out.println("Byee");
	 
	 System.out.println();
	 
	 //3rd Type:
	 
//	 try {
//		 int a = 9/3;
//		
//		 Employee emp = new Employee();
//		 emp= null; //NPE
//		 emp.name = "Tom";
//		 System.out.println("Hello Selenium");
//		 
//		 }
//	 catch (ArithmeticException e) {
//		 
//			 System.out.println("Arithmetic Exception might come"); //Bye is not getting Printed WHy?=> Because it is not coming to the catch block. this is only for AritheMetic exceptions:
//			 e.printStackTrace();
//		 }
//	 
//	 catch (NullPointerException e) { // Now Bye printed and nullpointerexception.
//		 System.out.println("NULLPOINTER Exception might come");
//		 e.printStackTrace();
//	}
//	 System.out.println("Byee");
//		
//	}
	 //4th Type: Can i have multiple Exceptions in single Try Block? Which exception is going to be handled?
//	 try { 
//		 int a = 9/0; //ONly the first ever coming exception is handled, no other expections handled.
//		        
//		 //so for that write another try block.
//		 Employee emp = new Employee();
//		 emp= null; //NPE
//		 emp.name = "Tom";
//		 System.out.println("Hello Selenium");
//		 
//		 }
//	5th Type: catch (Exception e) { // Super exception for runtime Exceptions.
//		e.printStackTrace();  //Here also only the first ever exception handled.
//	}
//	 catch (ArithmeticException e) {
//		 
//			 System.out.println("Arithmetic Exception might come"); //Bye is not getting Printed WHy?=> Because it is not coming to the catch block. this is only for AritheMetic exceptions:
//			 e.printStackTrace();
//		 }
//	 
//	 catch (NullPointerException e) { // Now Bye printed and nullpointerexception.
//		 System.out.println("NULLPOINTER Exception might come");
//		 e.printStackTrace();
//	}
	// System.out.println("Byee");
	 
	//6th Type: //Can you write super exception initial along with other exceptions? NO=> Unreachable code.
	//You need to write first more specific exceptions and last super exception.
	 
	 try {
		 int a =9/0;
		 System.out.println("Hello Selenium");
		 
		 Employee emp = new Employee();
		 emp = null;
		 emp.name= "vereesh";
	 }
	 catch(ArithmeticException e) {
		 System.out.println("Arithmetic Exception might come");
		 e.printStackTrace();
		 }
	 catch (NullPointerException e) {
		 System.out.println("NULLPOINTER Exception might come");
		 e.printStackTrace();
	}
	 
	 catch (Exception e) {
		e.printStackTrace();
	}
	 System.out.println("Byee");
	
	}
	 
	
	

	

}
