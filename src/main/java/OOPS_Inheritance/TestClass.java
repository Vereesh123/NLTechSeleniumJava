package OOPS_Inheritance;

public class TestClass {
	//Overriding methods also called as "Method Overriding", "Dynamic binding", Dynamic poly" & "Runtime Polymorphism":

	public static void main(String[] args) {
	//1stConcept:
		     BMW bw = new BMW();   //Note: all inherited classes from Parent class in the child class:=> Single Inheritance:
		     bw.start();  // Inherited from car class before, but i overriding the method from car class in the BMW=> Called Method Overriding.
		     bw.stop();   // Inherit method from car class:
		     bw.reFuel();  // Inherited from car class
             bw.autoParking(); // BMW Own individual method:
             System.out.println(bw.speed);
             bw.engine();
             bw.myLoading();
             bw.restart();  // We can access the final methods, but can't override.
           //Note: Can i create object of the same class?-> Yes
             BMW.billing();
             System.out.println("********************");
          // 2nd Concept:     
             Car c = new Car();
             Car.billing();
             c.restart();
            // c.speed= 30; // if the variable declared with the final, we cant change it outside.
             c.start();
             c.stop();
             c.reFuel();
             System.out.println(c.speed);
             c.engine(); //Here audi doesn't have overridden method, it actually  inheriting the properties from Car class.
           //c.autoParking; // Getting an error because it is BMW own method, we can't call this method with car reference variable.
             System.out.println("**************************");
             
           //3rd Concept:  
             Audi a = new Audi();
             a.start();  //Inherited from the Car class in the Audi class
             a.stop();
             a.reFuel();
             a.theftSafety(); // It is Audi class Own Individual method.
             a.engine();
             a.restart();
             Audi.billing();
         //  a.autoParking; // Siblings are not inherited:
             System.out.println("**********************************");
              
             //5th concept:
//              Converting the child class object to parent class or
//              Casting the child class object to parent class:
             
             Car c1 = new BMW(); //Called as "Top Casting":
              c1.start(); // Overridden method.
              c1.stop();   // Inherited method.
              c1.reFuel(); // Inherited method.
      //      c1.autoParking;   // BMW class own individual methods are not acceptable, because here Class reference is variable.  
              c1.engine();
              c1.restart();
              
              //Down casting:
              // Converting the parent class object to child class reference:
              
           // BMW bw1 = new Car(); // down casting is not supported in java=> for that we need go with type casting.
//              BMW bw1 = new Car();
//              bw1.start();
//              bw1.stop();
//              bw1.reFuel();
//              bw1.autoParking();
              
              
            //  Note: Now can we override engine method from the Vehicle to the Car & BMW class. => Yes
              
	}

}
