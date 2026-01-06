package accessModifier;

public class Car {
	
//	1.SameClass : Can access all modifiers
//	2. SamePackage, subClass : Can access only public, protected & defualt modifiers.
	//AcccessModifiers: Public , private, protected & default are accessModifiers in Java.
    //It defines the scope & level access for methods, variables and classes.
	public String name; //Your are writing a modifier before datatype, that will makes your modifier visible.
	private int price;
	protected String model;
	String licenseNo;  //Not giving any modifier before the dataType, by default concidered as "default accessModifier".
	
	public static void main(String[] args) {
		 Car c = new Car();
		 c.name = "Audi";
		 c.price = 80;
		 c.model = "A1";
		 c.licenseNo = "17f21a0372";
		 
		 System.out.println(c.name+": " +c.price+": " +c.model+": " +c.licenseNo);
		 
		 
//		                   dafault private protected public
// SameClass                Yes      Yes      Yes      yes
// SamePackage Subclass     Yes      NO       Yes      Yes 
//Same package NonSubClass  Yes		 No       Yes      Yes
//Diff package child class  NO       NO       Yes      Yes
//Diff package non subClass No       NO         NO       NO		 
	}

}
