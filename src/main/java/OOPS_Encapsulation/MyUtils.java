package OOPS_Encapsulation;

public class MyUtils {

	public static void main(String[] args) {
		 //Trying to create object of the "TestUtil" class: It is private.
		
		//TestUtil te = new TestUtil();// Not visible hence it is default constructor is private:
                                       // Solution: so for that we create another public method.
		   //te.m1();                     // Unresolve problem; the constructor TestUtil() is not visible.
	
	//Note:So for this type, we have make methods in the static in nature.
	     TestUtil.m1();
	     
	     System.out.println();
	    //1.  A class having a private constructor inside it:
	    //2.  Out is "static variable":
	}

}
