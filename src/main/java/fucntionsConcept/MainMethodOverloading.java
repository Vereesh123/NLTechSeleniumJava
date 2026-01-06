package fucntionsConcept;

import java.util.ArrayList;

public class MainMethodOverloading {
	  
	 public static void main(String[] args) {
		 System.out.println("This is the main method!");
	 }
	 
	public static void main(String a) {
		System.out.println(a);
	}
	public static void main(String a, int i) {
		System.out.println(a+ +i); 
	}
	public static void main(int i, String a) {
		System.out.println(i+ a);
	}
	
		//JVM calls only main method which has the correct syntax:	 
		 
		
		
		 
		    
	

}
