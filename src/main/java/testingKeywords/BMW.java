package testingKeywords;

public class BMW extends Car {  //Individual class.
	
	//1. "Super" help me to fetch parent class variables
    //2. Parent class constructors.
	//3. Parent class methods.[super.methodName, super.variableName, super [directly]constructor]
	
	//Note: Super keyword helps to call parent class constructors.
	  //    this keyword helps to clall the current class constructor.
	 //  While constructor calling this & super keyword has to be the first line of any constructor calling.
	int speed = 200;
	public void finalSpeed() {
		int carSpeed = super.speed;
		System.out.println("Car speed:" +carSpeed); 
		System.out.println("BMW speed:" +speed);  
	}
	
	@Override
	public void start() {
		super.start(); // Calling the parent class method.
		System.out.println("BMW class start method");
	}
	
	
	//NOte: Can super keyword work in a single class?=> NO:It is functionality given in java, whenever have the two classes [Parent & child releationship):

	
	    public BMW() {
	    	System.out.println("BMW class defautl const...");
	    }
	    
	    public BMW(int i) {
	    	super(10);  // It must have called the first line of any constructor calling.
	    	   // super(10); // Two time const.. not alloed for Ex: super(); super(10);           
	    	System.out.println("BMW class 1 const...");
	    	//super(10); // If super call here.=> Its not working.
	    }
	    
	    public BMW(int i, int j) {
	    	super(10);
	    	System.out.println("BMW class 2 const...");
	    	//super(10,20); always in first line
	    }
	    
	    //Can i call this & super in the same constructor? NO. problem.
	         //   Because both are to be the first line.=> ambiguity
}
