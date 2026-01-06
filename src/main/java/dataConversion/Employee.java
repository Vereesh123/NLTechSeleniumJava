package dataConversion;

public class Employee {

	public static void main(String[] args) {
		String x = "100";
		System.out.println(x+20); //String Concatenation result: 10020;

		//Coverting String to Numeric values:
		
	//String to Int:Wrapperclass[Integer/Generic methods].parseInt
		
		int value =Integer.parseInt(x);
		System.out.println(value);
		System.out.println(value+20);
    String y = "200$";          //NumberFormatException.
    System.out.println(y+20);
    //Integer.parseInt(y);    //getting NmberFormatException.
    
    //But i want to convert this, then How?
    int value2 = Integer.parseInt(y.replace("$", ""));
    System.out.println(value2);
      
            //String to Double:
    String price = "12.33";
    double value3 = Double.parseDouble(price);
    System.out.println(value3);
    System.out.println(value3+50);
    
    // String to Boolean:
    
     String st  = "false";
     boolean flag = Boolean.parseBoolean(st);
     if(flag) {
    	 System.out.println("Test case passed");
     }
     else {
    	 System.out.println("Test case failed");
     }
     
    // Int to String:
     
     int finalAmount = 1000;
     String finalA =String.valueOf(finalAmount);
     System.out.println(finalA);
    
     System.out.println(finalA.length());
     
     //Double to String:
     double test = 14.78;
     String test2 = String.valueOf(test);
     System.out.println(test2);
     System.out.println(test2+2);
     
     // Boolean to String:
     
     boolean f = true;
     String test4 = String.valueOf(f);
     System.out.println(test4.startsWith("t"));
     
// Wraper classes are by default "Static" in nature:
 //    1.  Helps to convert the one datatype to another type.
 //    2.  For defining the generics in the collections.
 //    3.  You can check the range of the dataTypes.
     
     
     //Check range of the DataTypes:
           System.out.println(Byte.MIN_VALUE);
           System.out.println(Byte.MAX_VALUE);
           System.out.println(Integer.MIN_VALUE);
           System.out.println(Integer.MAX_VALUE);
           System.out.println(Double.MIN_VALUE);
	}

}
