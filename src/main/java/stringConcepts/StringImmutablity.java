package stringConcepts;

public class StringImmutablity {
   //Means: We can't change the  current value/state of a particular object once it is created.
	//Once object is created; we cannot change the value but we do the modification:
	public static void main(String[] args) {
		String s = "Hello";  //stored in SCP:
		System.out.println(s);
		System.out.println(s+ "World");   //String concatenation; value has not changed.
		
		
		String t = "selenium";
		t = t+ "Java";
		System.out.println(t);
		
		String p = "selenium";
		System.out.println(p);
		
		String d ="7847773.39939";
		System.out.println(d);
		
		
		

	}

}
