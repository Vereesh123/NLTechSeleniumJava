package OOPS_Abstraction;

public interface UKMedical extends WHO2 {
	
	public void orthoService();  //abstract method
	public void neurologyService();
	public void pediaService();
	public void emergencyService(); //common property for all.
     
}
