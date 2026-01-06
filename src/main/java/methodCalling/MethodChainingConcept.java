package methodCalling;

public class MethodChainingConcept { //1. Non static - Non static methods=>you can call directly.
	
	public void m1() {     //methods in the same object, called themselves:
		System.out.println("m1 method");
		m2();
	}
	public void m2() {
		System.out.println("m2 method");
		m3();
		//m1();
	}
	public void m3() {
		System.out.println("m3 method");
		//m1(); //Infinite loop
	}

	public static void main(String[] args) {
		MethodChainingConcept chain = new MethodChainingConcept();
		//chain.m1();
		chain.m2();
//		chain.m3();

	}

}
