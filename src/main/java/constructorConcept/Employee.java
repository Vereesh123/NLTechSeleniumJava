package constructorConcept;

public class Employee {
	String name;  //these are the class variables defined are the global level which are in non static in nature, stored in the heap memory:
	int age;
	double salary;
	boolean isActive;
	char gender;
	         //Constructor is something , this will helps you to create an object of the class:
	
	// Rule for creating a constructor :
	
	  // 1. We can create the cons.. at class level only.
	  // 2. name of the constructor always remains same as that of className.
	  // 3. this help me to create the object of the class.
	  // 4. constructor will be called when an object of the class is created.
	   //5. Duplicate constructors are not allowed. 
	   //6. Constructor overloading is allowed.
	   //7. Constructors are not a functions, because it has a no return type.
	   //8. No business logic should be written inside the constructors, but functions can have that.
    
	public Employee() {
		System.out.println("It is a 0 parameter constructor!!");
	}
//	
//	public Employee() {    //Duplicate constr.. are not allowed.
//		
//	}
	
//	public Employee(int a) {
//		System.out.println("It is a 1 parameter constructor!!");
//	}
//	
//	public Employee(int a, int b) {
//		System.out.println("It is a 2 parameter constructor!!");	
//	}

	public static void main(String[] args) {
	       Employee e1 = new Employee();
//	       Employee e2 = new Employee(10);
//	       Employee e3 = new Employee(20, 40);

        //These are the constructor basic concepts and default constructor.
	}

}
