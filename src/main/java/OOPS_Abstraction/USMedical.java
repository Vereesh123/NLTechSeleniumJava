package OOPS_Abstraction;

public interface USMedical extends WHO2 {
	
	public void physioService();  //Abstract method having no Body, no Method implementation:
	public void oncologyService();
	public void dentalService();
	public void emergencyService();  //Common property for all 

	 int MIN_VALUE = 100;
	 
	 public static void printBill() {
		 System.out.println("US Medical -PrintBill method");
	 }
	 
	 default void medicalRecord() {
		 System.out.println("US Medical- medical record");
	 }
}
