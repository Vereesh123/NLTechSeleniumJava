package testingKeywords;

public class Car {
	int speed =100;  //1.Part
	
	public void start() {  //2:Part
		System.out.println("Car class start method");
	}
	
	public void stop() {
		System.out.println("Car class stop method");
	}
	
	public Car() { // 3rd Part
		System.out.println("Car class default constructor");
	}

	public Car(int i) { //Last Topic: Is there any i can call other constructor from this  within the same class? Yes
		this(10,20);  //Using this keyword //: Current class constructor.
		System.out.println("Car class 1 para constructor");
	}
	
	public Car(int i, int j) {
		System.out.println("Car class 2 para constructor");
	}
}
