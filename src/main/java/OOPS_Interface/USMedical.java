package OOPS_Interface;

public interface USMedical extends WHO,UNHO {
	
	//Concept of having a abstract methods is called as "Abstraction":
	public void physioService(); //No method Body & Abstract method.
    public void oncologyService(); // Abstract methods no method body, no method signature.
    public void dentalService();
    public void emergencyService(); //Common Service in all services.
    
    
    //7th Concept: By default all the variables in the interface static & final in nature:
    
    int MIN_FEE = 100;
    
    // After JDK 1.8 two major changes happened:
    
 // a. I can have static methods also in the interfaces with the body.
    
    public static void printBill() {
    	System.out.println("US Print Bill"); //how to call this?
    }
    
    // Can you override this method inside the fortisHospital?
    //Result: Cant override static methods anywhere.
    
// b. We can have the default non static methods in the interface with method body :
    
     default void medicalRecords() {
    	 System.out.println("US Medical records"); //How to call this?
     }
      //can i override default method inside the fortisHospital?:Yes
}
