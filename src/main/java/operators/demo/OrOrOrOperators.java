package operators.demo;

public class OrOrOrOperators {

	public static void main(String[] args) {
		//OR - | : Either of a single condition should true.
		
//		boolean c1 = false;
//		boolean c2 = false;
//		boolean c3 = true;
//		boolean c4 = false;
//		
//		if (c1 | c2 | c3 | c4) {   //T  | F => single condition true.
//			System.out.println("Hello Java");
//		}
//		else {
//			System.out.println("Bye Java");
//		}

		
		   //OROR ||=> same but as soon as it finds a single condition is true it will terminate the program.
		
		boolean c1 = true;
		boolean c2 = false;
		boolean c3 = false;
		boolean c4 = false;
		
		if (c1 || c2 || c3 || c4) {   //T  | F => single condition true, it will terminate it.
			System.out.println("Hello Java");
		}
		else {
			System.out.println("Bye Java");
		}
	}

}
