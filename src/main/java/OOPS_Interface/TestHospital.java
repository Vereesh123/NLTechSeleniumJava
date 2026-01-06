package OOPS_Interface;

public class TestHospital {

	public static void main(String[] args) {
		//USMedical u = new UsMedical(); // We can't create object for the Interface class for calling abstract methods:
		
		FortisHospital fh = new FortisHospital();
		 Medical.medicalNews(); //Inherited method from Medical Class
		 FortisHospital.medicalNews();
		 fh.researchAndDev(); //Overridden method from Medical Class
		 fh.covidVaccination(); //Overridden method from WHO Interface Class.
		 FortisHospital.printBill();
		 fh.medicalRecords();
		 fh.medicalRecords(); //Overridden methods will be call you.
		 System.out.println("**************************");
		 
		//FortisHospital own methods
		fh.opdService();
		fh.medicalTrainings();
		
		System.out.println("**********************");
		
		//USMedical Methods:
		 fh.physioService();
		 fh.oncologyService();
		 fh.dentalService();
		 System.out.println(USMedical.MIN_FEE);
		// FortisHospital.MIN_FEE = 40;  By default final in nature.
		 
		 System.out.println("**********************");
		 
		 //UKMedical Methods:
		 fh.orthoService();
		 fh.pediaService();
		 fh.neuroService();
		 
		 System.out.println("**********************");
		 
		 //IndianMedical Methods:
		 fh.entService();
		 fh.cardioService();

		 
		 System.out.println("**************************************");
		 
		// ******** FortisHospitalBranch****************
		 FortisHospitalBranch fis = new FortisHospitalBranch();
		 fis.physioService();
		 fis.oncologyService();
		 fis.dentalService();
		 
		 fis.orthoService();
		 fis.pediaService();
		 fis.neuroService();
		 
		 fis.covidVaccination(); //Overridden method from the FortisHospital:
		 System.out.println("*********************");
		 
		//IMP Topics:
		//Top casting with Interface & Classes: is topcasting allowed with interfaces? Yes.
		 
		 //Parent class reference to the child class object:
		 
		 USMedical usM = new FortisHospital();  //Top-Casting
		// What all methods we can access?
		 usM.physioService();  // Implemented methods of USMedical Class.
		 usM.oncologyService();
		 usM.dentalService();
		 //usM.orthoService();  //Cant access UKMedical.
		 //usM.entService();   // Cant access IndianMedical
		 
		 usM.covidVaccination(); //Coming from WHO, extends USMedical;
		 usM.emergencyService(); // Common Property.
		 //usM.opdSerivce();  // Individual method from FortisHospital
		//Because of Reference check type is failed. 
		USMedical.printBill();
		 
		 
		 System.out.println("*************************");
		 
		 //How to call UKMedical methods?=> Again topcasting for UKMedical;
		 UKMedical uk = new FortisHospital();
		 uk.orthoService();
		 uk.neuroService();
		 uk.pediaService();
		 uk.covidVaccination();
		 uk.emergencyService();
		 
		 
		 //6th: Down Casting
		 //FortisHospital fhp = new USMedical(); //We cant create on object of the interface; DownCasting not allowed in interfaces.
		 
		// Can one interface extends two interfaces?=> Yes
		// for that change the UNHO class to interface and check
		// public UsMedical extends WHO, UNHO{
		 
		// TopCasting: Interface to Interface:
		 
		 UKMedical ukMedical = (UKMedical)usM;
		 ukMedical.orthoService();
		 ukMedical.pediaService();
		 ukMedical.neuroService();
		
	}

}
