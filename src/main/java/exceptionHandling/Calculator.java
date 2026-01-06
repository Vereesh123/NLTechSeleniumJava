package exceptionHandling;

public class Calculator {
	
	public static void div(int a, int b) { //Exceptions are always in methods, not Main method.
		try {
		int c =a/b; // 10/0 :-> Exception
		System.out.println("Div is:" +c);
		}
//		catch(ArithmeticException e) { // 3rd Part: Instead of write "ArithMetic" cna i write RunTimeException in the paranthesis.=> Yes.
//			e.printStackTrace();
//		}
//		catch(RuntimeException e) { //Instead of write "Exception" it is super class run & compile time exceptions.=> Yes.
//			e.printStackTrace();
//		}
//		
//		catch(Exception e) { //Instead of this can i write "Throwable" : Yes, because it is super class of exception.
//			e.printStackTrace();
//		}
		
		catch(Throwable e) { // Instead of this can i write "Object":NOO.
			e.printStackTrace();
		}
	}

	       public static void main(String[] args) { //Exceptions handled at the method, not at the calling method.
	        Calculator.div(20, 2);
	         div(10,0);  //Here also expection occurs.

	     System.out.println("Bye");
	     
	     
	     //Note: Object is the super super class of exception; Throwable is the subclass of object class; an exception is the subclass of "Throwable" class:
	     
	     // Exceptions: RuntimeException, CompileTimeException:
	            //      1.Unchecked Exceptions => Occur at RunTime  2. Checked Exceptions=>Occur at compileTime.
	}                   //1. ArithmeticException.
	                   // 2. ArrayIndexOutOfBoundException
	                   // 3.NullPointerException.
	                    //4.ClassCastException

}
