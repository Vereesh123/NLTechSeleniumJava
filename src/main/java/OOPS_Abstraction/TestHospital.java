package OOPS_Abstraction;

import OOPS_Interface.IndianMedical;

public class TestHospital {

	public static void main(String[] args) {
		
		FortisHospital fh = new FortisHospital();
		System.out.println("***** USMedical****************");
		fh.physioService();
		fh.oncologyService();
		fh.dentalService();
		System.out.println(USMedical.MIN_VALUE);
		//System.out.println(FortisHospital.MIN_VALUE);
		System.out.println(fh.MIN_VALUE);
		USMedical.printBill();
		fh.medicalRecord();
		
		
		System.out.println("***** UKMedical****************");
		fh.orthoService();
		fh.neurologyService();
		fh.pediaService();
		
		
		System.out.println("***** IndianMedical****************");
		fh.entSerice();
		fh.cardioService();
		
		System.out.println("***** Common Methods****************");
		fh.emergencyService();
		
		System.out.println("***** FH OWN methods****************");
		fh.opdServices();
		fh.medicalTrainings();
		FortisHospital.printBill();
		
		System.out.println("*****Inherited Methods from Medical***********");
		fh.researchAndDev();
		Medical.medicalNews();
		FortisHospital.medicalNews();
		
		System.out.println("***WHO Own method***");
		fh.covidVaccination();
		
		System.out.println();
	//   **************** Top Casting******************
		
		USMedical usM = new FortisHospital();  //Child to parent interface topcasting.
		usM.physioService();
		usM.oncologyService();
		usM.dentalService();
		usM.emergencyService();
		usM.covidVaccination();
		usM.medicalRecord();
	    USMedical.printBill();
	    
	    System.out.println("******* Interface to Interface Topcasting");
	    
	   // Interface to Interface: to solve the diamond problem:
	   //USMedical & UKMedical both are Interfaces:
	    UKMedical ukMedical = (UKMedical)usM; //Interface to Interface Topcasting.
	    ukMedical.orthoService();
	    ukMedical.pediaService();
	    ukMedical.neurologyService();
	    ukMedical.emergencyService();
	    ukMedical.covidVaccination();
	    
       System.out.println();
	    
	    InidanMedical indianMedical = (InidanMedical)ukMedical;
	    indianMedical.entSerice();
	    indianMedical.cardioService();
	    indianMedical.emergencyService();
	    indianMedical.covidVaccination();
	    
	    
	 
	    
	    
	}

}
