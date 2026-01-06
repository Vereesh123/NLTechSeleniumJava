package Mypackage;

public class BMW extends Car {
	
   @Override
	public void autoParking() {
		System.out.println("BMW class Auto parking Public method");
	}
   
   @Override
   public void reFuel() { //override protected in two ways: 1.write super access modifier "public" /also write "protected".
		System.out.println("BMW class protected refuel method");
	}
   
//   @Override
//   private void stop() {
//		System.out.println("Car class private stop method"); //Cant be Override.
//	}
   
   
   public void start() { //Overridden 3 ways: using public, default & Protected these are the superaccess modifers.
		System.out.println("BMW class default start method");
	}
	public static void main(String[] args) {
		
		BMW b = new BMW();
		b.autoParking();
		b.reFuel();
		b.start();
		

	}

}
