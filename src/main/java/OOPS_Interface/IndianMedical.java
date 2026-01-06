package OOPS_Interface;

public interface IndianMedical extends WHO { // 3rd part : Extend  one interface to another interface:
	public void entService();  // WHO interface is above these 3 interfaces.
	public void cardioService();  //all abstract methods.
	public void emergencyService(); //Common Property

}
