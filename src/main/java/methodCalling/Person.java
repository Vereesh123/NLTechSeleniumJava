package methodCalling;

public class Person { //2. static- static methods can be called directly.
	
	public static void t1() {   //these static methods also stored in the same CMA. so they can call themselves.
		System.out.println("static t1 method");
		t2();
	}
	public static void t2() {
		System.out.println("static t2 method");
		t3();
	}
	public static void t3() {
		System.out.println("static t3 method");
		//t1();
	}

	public static void main(String[] args) {
		
        //Person p = new Person();
        t1();
       // t2();
        //t3();
	}

}
