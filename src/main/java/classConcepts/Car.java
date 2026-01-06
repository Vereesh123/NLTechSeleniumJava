package classConcepts;

public class Car {
	   
	  String name;
	 final static int wheels=4; // Here we can change wheels value any type or change any body; we can use final keyword;
	  String vehicleNumber;
	  int price;

	public static void main(String[] args) {
		
		Car c1 = new Car();
		c1.name = "Toyota";
		//c1.wheels = 4;
		c1.vehicleNumber = "Apo23748";
		c1.price = 75000;
		
		Car c2 = new Car();
		c2.name = "Suzuki";
		//c2.wheels = 4;
		c2.vehicleNumber = "Apo23749";
		c2.price = 85000;
		
		Car c3 = new Car();
		c3.name = "Mahindra";
		//c3.wheels = 4;  // when declare the static keyword; should be accessed in static way: We declare on the class level; static int wheels =4;
		c3.vehicleNumber = "Apo23750";
		c3.price = 95000;
		  
		///****wheels = 6;
		
//		System.out.println("NAME:" +c1.name+",WHEELS:"+c1.wheels+", VEHICLENUMBER:" +c1.vehicleNumber+", PRICE:" +c1.price);
//		System.out.println("NAME:" +c2.name+",WHEELS:"+c2.wheels+", VEHICLENUMBER:" +c2.vehicleNumber+", PRICE:" +c2.price);
//		System.out.println("NAME:" +c3.name+",WHEELS:"+c2.wheels+", VEHICLENUMBER:" +c3.vehicleNumber+", PRICE:" +c3.price);
		
         //Note: Here the wheels are the common property: so that we can utilize the memory :
		 // So for that we declare the static keyword: Mainly memory management:
		// Static: should be accessed in 3 ways:
		    //1. with the help of className;
		    //2. Directly;
		   //3. Through the reference variable: so that we declare directly or using classname.property:
		
//		1. System.out.println("NAME:" +c1.name+",WHEELS:"+wheels+", VEHICLENUMBER:" +c1.vehicleNumber+", PRICE:" +c1.price);
//		System.out.println("NAME:" +c2.name+",WHEELS:"+wheels+", VEHICLENUMBER:" +c2.vehicleNumber+", PRICE:" +c2.price);
//		System.out.println("NAME:" +c3.name+",WHEELS:"+wheels+", VEHICLENUMBER:" +c3.vehicleNumber+", PRICE:" +c3.price);
		
		System.out.println("NAME:" +c1.name+",WHEELS:"+Car.wheels+", VEHICLENUMBER:" +c1.vehicleNumber+", PRICE:" +c1.price);
		System.out.println("NAME:" +c2.name+",WHEELS:"+Car.wheels+", VEHICLENUMBER:" +c2.vehicleNumber+", PRICE:" +c2.price);
		System.out.println("NAME:" +c3.name+",WHEELS:"+Car.wheels+", VEHICLENUMBER:" +c3.vehicleNumber+", PRICE:" +c3.price);
	}

}
