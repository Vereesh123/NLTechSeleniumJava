package accessModifier;

public class BMW extends Car {  //SubClass

	public static void main(String[] args) {
		
	       BMW b = new BMW();
	
	         b.name = "Honda";
	         //b.price = 50;
	         b.model = "BMW51";
	         b.licenseNo = "AP20988";
	         System.out.println(b.name+": " +b.model+": " +b.licenseNo);
			 

	}

}
