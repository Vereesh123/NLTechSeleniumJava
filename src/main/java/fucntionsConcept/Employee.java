package fucntionsConcept;

public class Employee {
	
	   //Functions concept: 4 types of functions are there;
//	        1. No Input No Return type;
//	        2. No Input Some Return type;
//	        3. Some Input Some Return type;
//	        4. Some Input No Return type;
	
	     public void test() {
	    	 System.out.println("This is the test method:");
	    	// return 10;   //Void & Return never be together:
	    	  //return;     //Only this will applicable:
	     }
	     
	     public String getTrainerName() {
	    	 System.out.println("Get the trainer name");
	    	 String name = "Vereesh";    //Here void is turned into a String:
	    	 return name;
	     }
	     
	     public int addNumbers(int a, int b) {
	    	 System.out.println("adding two numbers");
	    	 int sum =0;
	    	 sum = a+b;
	         return sum;
	     }
	     
	     public void numberMethod(int a) {
	    	 System.out.println("I am printing the number given to me:" +a);
	     }

	public static void main(String[] args) {
		
		 Employee emp = new Employee();
                  emp.test();
                  emp.getTrainerName(); // Only for this print only the main string.Not the property.
                  // So for that we need to write Property and that datatype:
                   String value = emp.getTrainerName();
                   System.out.println("Name of the Trainer:" +value);
                   if(value.equals("Mahesh")) {
                	   System.out.println("Name found!!!");
                   }
                   else {
                	   System.out.println("Name not found!!!");
                   }
                   
                //   emp.addNumbers(29, 30);
                   
                   int sumNumber = emp.addNumbers(30, 20);
                   System.out.println("Total sum:" +sumNumber);
                   
                   emp.numberMethod(sumNumber);
	}

}
