package stringConcepts;

public class StringConcept {

	public static void main(String[] args) {
	    //Memory Utilization:Objects stored=> Heap memory;
        // Non static methods=>Heap;
        //Object reference => Stack;
        //static methods & static variables=> cma                                             
		                                             
		//Local variables stored=> Stack;
		//Global variables stored=> Heap;
		//Static variables stored=> cma;
		//Non static methods=>heap;
		//static methods=>cma;
		
		//Strings stored in scp: "String Constant Pool": Belongs to Heap memory
		
		//1.st way to create is String is String literals.
		String s ="selenium";  //1st way to intialize the string; [Only 1 value in the scp]
		
		//2nd way to storing the values: String is also a predefined class.
		String s1 = new String("testing");  //stored in heap & scp also:
		                                    //2 places your values will be stored in scp and object.
		
		
		String s2 = "selenium"; //Here the same value of selenium, so going to refer the same selenium.
		                          //Never allows the duplicate values; // 0 value.
		
		String s3 ="testing";  //In scp duplicates are not allow; 0 value;
		String s4 = "testing";  //0 value;
		String s5 = new String("testing");//only 1 value is created, because of new string; one more object is created.
		
		//Interview Questions:
		System.out.println(s3==s4); //true
		System.out.println(s3==s1);//these are not refering to the same location; //false
		System.out.println(s1==s5); //false; your are comparing two different objects;
		
		// Now compare : .equals()  => Method:
		System.out.println(s1.equals(s5)); //true
		
		String name = new String("Java");  //2 values will be created:
		
		String n1 = "Java"; // No new value will be created in the scp.
		
		
		
	}

}
