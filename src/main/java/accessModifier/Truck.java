package accessModifier;

public class Truck {  //Non SubClass

	public static void main(String[] args) {
	//Where it is also parent class, how to access car class properties in this Truck?

		   Car ci = new Car();
		   ci.name = "Truck";
		   ci.model = "AP1011";
		   ci.licenseNo = "AP202So";
		   System.out.println(ci.name+": " +ci.model+": " +ci.licenseNo);
			 
	}

}
