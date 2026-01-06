package methodCalling;
                        // Here 3 non static & 3 static methods.
public class StaticNonstaticMethodCalling { //3. Non static to static methods can be called via className.
	public void m1(StaticNonstaticMethodCalling obj2) {     //methods in the same object, called themselves:
		System.out.println("m1 method");
		StaticNonstaticMethodCalling.t1(obj2); //static method calling in the non static method.
		m2();//Non static to Non static.  
	}
	public void m2() {
		System.out.println("m2 method");
		
		
	}
	public void m3() {
		System.out.println("m3 method");
		
	}
	public static void t1(StaticNonstaticMethodCalling obj1) {   //these static methods also stored in the same CMA. so they can call themselves.
		System.out.println("static t1 method"); // can you call non static method from static?
		//StaticNonstaticMethodCalling.m ==> No input here.
		 t2(obj1); //static to static.
	}
	public static void t2(StaticNonstaticMethodCalling ob) {
		System.out.println("static t2 method");
//		StaticNonstaticMethodCalling obj = new StaticNonstaticMethodCalling();
//		obj.m1();  //1st way but another method is also there.!!By giving reference in the parameter.
		ob.m2();    
	}
	public static void t3() {
		System.out.println("static t3 method");
		
	}

	public static void main(String[] args) {
		StaticNonstaticMethodCalling sm = new StaticNonstaticMethodCalling();
		sm.m1(sm); //call by reference way to call a method. 
		

	}
	//1. Non static - Non static methods=>you can call directly.
	//2. static- static methods can be called directly.
	//3. Non static to static methods can be called via className.
	//4.Non static method calling from static methods==> can only be done via object reference and this process is called as "Call By Reference".

}
