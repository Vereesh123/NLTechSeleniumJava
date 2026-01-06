package OOPS_Interface;

public class FortisHospital extends Medical implements USMedical, UKMedical, IndianMedical {  //Using Implements Keyword and use "," and add another interface 
 //Extends only One class:
//************** Methods from USMedical*****************
	@Override
	public void physioService() {
		System.out.println("FH- Physio Services");
	}

	@Override
	public void oncologyService() {
		System.out.println("FH- Oncology Services");	
		}
	
    @Override
	public void dentalService() {
		System.out.println("FH- Dental Services");
	}

  //************** Methods from UKMedical*****************
	@Override
	public void orthoService() {
		System.out.println("FH- Ortho Services");
		}

	@Override
	public void pediaService() {
		System.out.println("FH- Pedia Services");
		}

	@Override
	public void neuroService() {
		System.out.println("FH- Neuro Services");
		}

	//************** Methods from IndianMedical*****************
	
	@Override
	public void entService() {
		System.out.println("FH- ENT Services");
	}

	@Override
	public void cardioService() {
		System.out.println("FH- Cardio Services");
		
	}
	
	//************** FortisHospital Own Individual methods*****************

	public void opdService() {
		System.out.println("FH- OPD Services!!");
	}
	public void medicalTrainings() {
		System.out.println("FH- Medical Trainings!!");
	}

	@Override
	public void emergencyService() {  //Common property only one time implemented.
		System.out.println("FH- Emergency Services!!!");
		
	}
	
	//Now how to utilize this methods? So that create one separate TestHospital Class with main method:

	@Override
	public void researchAndDev() {
		System.out.println("FH Class - R&D Center");
	}

	@Override
	public void covidVaccination() {
		System.out.println("FH- Covid Vacination Center!!");
	}
     // The concept of Method Over riding a static method in class is called as Method Hiding and not Method Overriding.
	public static void printBill() {
    	System.out.println("FH- print Bill"); 
    }
	@Override
	public void medicalRecords() {
   	 System.out.println("FH- Medical records"); //How to call this?
    }
	
	//Rules for Class and Interface:
	 // 1. Call:=> Class to Class ==> using "extends" Keyword.
	 // 2. Call:=> Interface to Interface ==> "extends" Keyword.
	 // 3. Call:=> Class to Interface/Interface to class==> "Impliments" keyword
}
