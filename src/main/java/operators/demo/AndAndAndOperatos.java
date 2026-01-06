package operators.demo;

public class AndAndAndOperatos {

	public static void main(String[] args) {
		
		//& Operator: All conditions should be true:
		
//		 boolean c1 = true;
//		 boolean c2 = true;
//		 boolean c3 = true;
//		 boolean c4 = true;
//		 
//		 if(c1 & c2 & c3 & c4) {  //T & F & F & T => False=> Bye Java; & T & T & T & T => True=> Hello Java.
//			 System.out.println("Hello Java");
//		 }
//		 else {
//			 System.out.println("Bye Java");
//		 }
		                     //Short Cirucit
		// && Operator: All conditions should be true but as soon as it finds a single condition fails it will terminate the entire program.
		boolean t1 = true;
		boolean t2 = true;
		boolean t3 = true;
		boolean t4 = true;
		
		if (t1 && t2 && t3 && t4) {   //T & F => False, so it will terminate the program.
			System.out.println("Hello Java");
		}
		else {
			System.out.println("Bye Java");
		}

	}

}
