package stringConcepts;

public class StringBuilderBuffer {
	  //So there any other ways to create the Strings:
      // Alternative for String classes:--> StringBuilder & StringBuffer:
	  //these are String mutable classes solving the problem of string immutability:

	    public static void main(String[] args) {
	    	//Both SBuilder & SBuffer don't follow the concept of SCP.
	    	//Both are mutable classes solving the problem of String immutability:
	    	
	    	StringBuilder sb= new StringBuilder("selenium"); //Only one value/object is created.
	    	System.out.println(sb);
	    	
	    	//How to concatinative two Strings i.e, is method called "append":
	    	sb.append("Java");
	    	System.out.println(sb); 
	    	
	    	System.out.println("*****************************");
	    	
	    	StringBuffer sbuffer = new StringBuffer("testing");
	    	System.out.println(sbuffer);
	    	sbuffer.append("Java");
	    	System.out.println(sbuffer);
		

	}

}
