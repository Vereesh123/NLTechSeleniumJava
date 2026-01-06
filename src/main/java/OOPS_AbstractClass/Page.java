package OOPS_AbstractClass;

public abstract class Page {
	
	//Page class is the super class of all the classes->conceder.
//abstract class can have both abstract and non-abstract methods:
	
	int price =100; //variables
	public abstract void title(); // In abstract we explicit mention "abstract" keyword.
	
	public abstract void url();
	
	public final void displayLogo() {
		System.out.println("Page class logo method");
	}
	
	public void defaultLoadingTime() {
		System.out.println("Loading time is 10 sec");
	}
	
	public static void footers() {
		System.out.println("Page footers");
	}
	
	//IIMP:Can i create constructor of abstract class?=> Yes, Because child class can have object so.
	   //  Can i create constructor of an interface?=>NO.
	   public Page() {
		   System.out.println("Abstract class defautl constructor");
		   
	}
	   public Page(int i) {
		   System.out.println("Abstract class 1 param constructor" +i);
		   
	}
	   public Page(int i, int j) {
		   System.out.println("Abstract class 2 param constructor" +i +j); // Here also default, 1, 2 parameter constructors, so which constructor will be called?
		   
	}
	   //  NOTE: If Page class also default, 1 & 2 parameters again also By default constructor will be called first.
	   
	   //   Note: So whenever you have a child & Parent relation ship , whenvver you have constructor in your child class, definetly you have parent class constructor has to be called; by default defualt constructor called.
}
