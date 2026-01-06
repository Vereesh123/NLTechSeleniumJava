package constructorConcept;

public class Car {
 //REQUIREMENTS:
	//1. car has the name and price
	//2. car has some name, price and model
	//3. car is having name, license number price and model
	//4. if the car has name, color, license number, price and model
	//5. if you dont have any value or the field you cant register the car. //imp
	
	String name;
	int price;
	String licenseNum;
	String model;
	
	//if i have only of the name.
	public Car(String name) {
		
		this.name = name;
		System.out.println("Car Name is:" +name);
	}
	public static void main(String[] args) {
		Car c1 = new Car("Audi");
		System.out.println(c1.name+ ":" +c1.price);   //Assignment: take 4 ,5 variables: with name, price, name price, name price license and name price, license and model
       // update the car price?
		c1.price = 989999;
		System.out.println(c1.name+ ":" +c1.price);
	}

	

}
