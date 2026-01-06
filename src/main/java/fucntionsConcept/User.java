package fucntionsConcept;

public class User {  
	//1.WAP for student marks based on their names:
	//2. WAP for launch browser using diff browser drivers.
	
	   int bill = -1;
	public int generatBillAmount(String name) {
		System.out.println("Name of the person is");
		if(name.equals("John".toLowerCase())) {
			bill = 10000;
			//return bill;
					}
		else if(name.equals("peter".toLowerCase())) {
			 bill = 12000;
//			//return bill;
		}
	else if(name.equals("Mary".toLowerCase())) {
		 bill = 500;
//			//return bill;
		}
		else if(name.equals("Hello".toLowerCase())) {
			bill = 3000;
			//return bill;
		}
	return bill;
		
		
	}
	public static void main(String[] args) {
		User user = new User();
	int totalBill=	user.generatBillAmount("mary");
	System.out.println("Your bill amount is:" +totalBill);
		
		
		
		
		 
    		
	}       
	

}
