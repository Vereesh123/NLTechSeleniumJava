package OOPS_Abstraction;

public class  FortisHospital extends Medical implements USMedical,UKMedical,InidanMedical {
  //int MIN_VALUE= 40;
	@Override
	public void physioService() {  //Implmented/ Overided methods from US, UK & IndialMedical Interfaces.
		System.out.println("FH- Physio serice");
		}

	@Override
	public void oncologyService() {
		System.out.println("FH- Oncology service");
		}

	@Override
	public void dentalService() {
		System.out.println("FH-Dental service");
		}

	@Override
	public void orthoService() {
		System.out.println("FH-Ortho service");
		}

	@Override
	public void neurologyService() {
		System.out.println("FH-Neurology service");
		}

	@Override
	public void pediaService() {
		System.out.println("FH-Pedia service");
		}

	@Override
	public void entSerice() {
		System.out.println("FH-ENT service");
		}

	@Override
	public void cardioService() {
		System.out.println("FH-Cardio service");
		
	}

	@Override
	public void emergencyService() {
		System.out.println("FH-Emegency service");
		
	}
	 
	public void opdServices() { // Fortis Own individual method
		System.out.println("FH- OPD services");
	}
	
	public void medicalTrainings() {  //Fortis Own Individual method
		System.out.println("FH- Medical Trainings!!");
	}
	
	@Override
	public void researchAndDev() {
		System.out.println(" FH- Class-Medical Class - R&D Center");
	}

	@Override
	public void covidVaccination() {
		System.out.println("FH- WHO Overide Covid Vaccination method");
		
	}
 
	public static void printBill() {
		 System.out.println("FH- Medical -PrintBill method");
	 }
	@Override
	public void medicalRecord() {
		 System.out.println("FH Medical- medical record");
	 }
}
