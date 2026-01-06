package OOPS_Inheritance;

public class BMW extends Car{
	
//	Rules for Method Over riding:
	// 1. Same signature should be there in the child class as that of parent class.
	// 2. Same number of parameters.
	// 3. Same Return type.
	// 4. Same name of the method.
	// 5. This method overriding concept can only apply with Inheritance with multiple classes.
	
	//int speed = 100;  //Inherited from the Car class.
    @Override
	public void start() {   //Override method from  Car class.
		System.out.println("BMW car start method!");
	}
    @Override
    public void engine() {
    	System.out.println("BMW car engine method!");
    }
	 
	 public void autoParking() {
		 System.out.println("BMW car autoParking feature!!");
	 }
	 
	 public void myLoading() {  //This is called as =>"Has-A Relationship":
		 Truck t = new Truck();
		 t.loading();
	 }
//	 @Override  // final methods can not be overrided.
//	 public void restart() {
//		 System.out.println("BMW car final method!!");
//	 }
	 
	  // The concept overriding is a static method in java is termed as  Method Hiding and not Method Overriding.
//	 public static void billing() {
//		 System.out.println("BMW class static method");
//	 }

}
