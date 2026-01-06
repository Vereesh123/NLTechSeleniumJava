package fucntionsConcept;

public class A {   //Class A having main method & class B having main method.
                  //QUestion is: How to call class B in the class A main method.
	public static void main(String[] args) {
		System.out.println("A class main method");
		B.main(args);
	}

}
