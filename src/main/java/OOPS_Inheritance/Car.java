package OOPS_Inheritance;
  //Inheritance will only connection between the parent  and child:
  //Sibling methods are not inherited:
  // 1. Single Inheritance
  // 2. Multiple Inheritance:
  // 3. Multilevel Inheritance:
  // 4. Hybrid Inheritance:
  // 5. Hiraechi inheritance:
public  class Car extends Vehicle { // If the class is declared with final => You can not inherited.
	final int speed = 40;  //variables can never be overridden But they Inherited.
	
	public void start() {
		System.out.println("Car class start method!");
		}
	public void stop() {
		System.out.println("Car class stop method!!");
	}
	
	public void reFuel() {
		System.out.println("Car classs reFuel method!!!");
	}
	@Override
	public void engine() {
		System.out.println("Car class engine method!!");
	}
	
	//6th concept:
    // If the methods are in final:
	
	public final void restart() { // final method can be inherited, but can't override.
		System.out.println("Car class final method!!");
	}
	
	public static void billing() {  // Static methods can't be overided, but we can access it.
		System.out.println("Car class static method!!");
	}
	
}
