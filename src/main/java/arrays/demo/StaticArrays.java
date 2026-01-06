package arrays.demo;

import java.util.Arrays;

public class StaticArrays {

	public static void main(String[] args) {
		 //Two types of Arrays: 1. Static Arrays:
		 //                     2. Dynamic Arrays:
		
		// Types of Array declaration:
		    // 1. With the help of New Keyword:
		    // 2. With the help Array literals:
		
	    //1st Type:	
//		int i[]= new int[6]; //Total length =>6; HighestIndex =>length-1; lowest Indes => 0:
//		
//		i[0]= 100;
//		i[1]= 200;
//		i[2]= 300;
//		i[3]= 400;
//		i[4]= 500;
//		i[5]= 600;
//		//i[6]= 700;
//		
//	     // Length:  
//		System.out.println("Total Length:" +(i.length));
//		System.out.println("HighestIndex:" +(i.length-1));
//		
//		//System.out.println(i[6]); //Since we dont have 6th index=> ArrayIndexOutOfBoundException=>AIOBE:
//	    // System.out.println(i[-1]); //Since The index is negative => AIOBE.
//		 System.out.println(i[2]);
//	     System.out.println(i[5]);
//	     System.out.println(i[3]);
//	     System.out.println("========!!!");
//	     
//	            // 2nd Type:
//	     
//	     int p[]= new int[100];
//	     p[0]= 1000;
//	     p[5]= 2000;
//	     p[10]= 3000;
//	     p[55]= 5000;
//	     p[95]= 1000;
//	     
//	     System.out.println(p[0]);
//	     System.out.println(p[1]);//
//	     System.out.println(p[2]);// Since I dont have other index values but compiler will print default values
//	     System.out.println(p[3]);//
//	     System.out.println(p[5]);
//	     System.out.println(p[10]);
//	     System.out.println(p[55]);
//	     System.out.println(p[95]);
	     
	     System.out.println("================!!!");
	     
	     //#3rd Type:  Using for loop with index values:
	     
//	     int x[]= new int[6];
//	     x[0]= 50;
//	     x[1]= 60;
//	     x[2]= 70;
//	     x[3]= 80;
//	     x[4]= 90;
//	     x[5]= 10;
//	     
//	     System.out.println(x.length); //Total Length: 6
//	     System.out.println(x.length-1); //Highest Index:5
	     System.out.println("===========================!!!");
	     
//	     for(int a=0; a<=5;a++) {
//	    	 System.out.println(x[a]);
//	    	 //System.out.println(a[x]); // This is invalid Expression:
//	     }
	     
	             //Another type using for loop with length and variable:
	     
//	        for(int a=0; a<=x.length-1; a++) {   // if a<=i.length=> use i.lenght-1 or use only a<i.length]
//	        	System.out.println(x[a]);        // a<=i.length => Getting AIOBE
//	        }
	        
	        
	        //4th Type: Using For-Each loop with New Keyword:
//	         for(int user: x) {
//	        	 System.out.println(user);
//	        	 //System.out.println(user[i]);// This is Invalid Expression:
//	         }
	         
	          //5th Type : Using "Arrays String method" Instead of loops: 
	           //WAP to all the dataTypes:
	          int a[]= new int[4];
	          a[0]= 10;
	          a[1]= 20;
	          a[2]= 30;
	          a[3]= 40;
	          
	          System.out.println(Arrays.toString(a));
	          
	          byte b[]= new byte[3];
	          b[0]= 1;
	          b[1]= 2;
	          b[2]= 3;
	          System.out.println(Arrays.toString(b));
	          
	          short s[]= new short[3];
	          s[0]= 11;
	          s[1]= 12;
	          s[2]= 13;
	          System.out.println(Arrays.toString(s));
	          
	          float f[]= new float[3];
	          f[0]= 12.2f;
	          f[1]= 13.2f;
	          f[2]= 14.2f;
	          System.out.println(Arrays.toString(f));
	          
	          double d[]= new double[3];
	          d[0]= 20.22;
	          d[1]= 30.22;
	          d[2]= 40.22;
	          System.out.println(Arrays.toString(d));
	          
	          long l[] = new long[3];
	          l[0]= 2999;
	          l[1]= 3999;
	          l[2]= 4999;
	          System.out.println(Arrays.toString(l));
	          
	          String browser[] = new String[3];
	          browser[0]= "chrome";
	          browser[1]= "edge";
	          browser[2]= "safari";
	          browser[0]= "chromium";
	          System.out.println(Arrays.toString(browser));
	       
	      
	     
	  
	     
	          
	    
	       
	       
		                     
		

	}

}
