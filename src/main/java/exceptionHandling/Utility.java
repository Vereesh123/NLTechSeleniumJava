package exceptionHandling;

import javax.management.RuntimeErrorException;

//Such type of exceptions, we dont know what it is, create your own customize exception.:>Handled using "throw".
// 1. Defined inside the method body.
// 2. Create an object of the class.
// 3. Throw only one time  to customize the exception in a method.
// 4. Throw keyword, majorly set or throw our customize exception [RunTimeExceptions].


public class Utility {  //Throw Keyword Concepts:

	public static void main(String[] args) {
		try {
		 int i = 9/0;
		 System.out.println(i);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("I am the Finally Block");
		}
		 System.out.println("Hello");

	}

}
