package OOPS_Encapsulation;

public class TestUtil {
	  //4th concept: Create a private constructor:
	
	private TestUtil() {
		System.out.println("Its private constructor..");
	}
	
	public static void m1() {
		System.out.println("m1 method");
	}

	public static void main(String[] args) {
		TestUtil tu = new TestUtil();
		

	}

}
