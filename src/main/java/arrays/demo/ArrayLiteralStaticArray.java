package arrays.demo;

import java.util.Arrays;

public class ArrayLiteralStaticArray {

	public static void main(String[] args) {
		 //2nd Type Of Declaration: Array Literals:
		
		    //int i[]= {1,2,3,4,5,6,7};
		    
		        //System.out.println("Total Length/Size:"+(i.length));
		       // System.out.println("Highest Index:"+(i.length-1));
		        
//		        System.out.println(a[0]);
//		        System.out.println(a[1]);
//		        System.out.println(a[2]);
//		        System.out.println(a[3]);
//		        System.out.println(a[4]);
//		        System.out.println(a[5]);
//		        System.out.println(a[6]);
		       // System.out.println(a[7]);
		        
//		          for(int a=0;a<=6; a++) {
//		        	  System.out.println(i[a]);
//		          }
		        
//		         for(int a=0; a<=i.length-1;a++) {
//		        	 System.out.println(i[a]);
//		         }
//		         System.out.println("====================!!!!");
//		    		//or
//		    		for(int b=0; b<i.length;b++) {
//		    			System.out.println(i[b]);
//		    		}
		        
		        //for-each loop:
		        
//		        for(int user:i) {
//		        	System.out.println(user);
//		        }
//		    			
		        //Using arrays string method:
		        
		       // System.out.println(Arrays.toString(i));
		
		        String browser[] = {"chrome", "edge","safari", "opera"};
		        System.out.println("Total size:" +(browser.length));
		        System.out.println("HighestIndex:" +(browser.length-1));
		        
		        System.out.println(Arrays.toString(browser));
		        browser[0]=  "chromium";
		        System.out.println(Arrays.toString(browser));
		        System.out.println(browser[0]);
		
		    // ***IMP Method: Object Method: We can any data type and any number of values:
		
//		         Object obj[]= {"Vereesh", 72, "gooty", 99999, true, 72.28f};
//		         System.out.println(Arrays.toString(obj));
//		         obj[0] ="Vereesh@tecnics.com";
//		         System.out.println(Arrays.toString(obj));
		        
		        Object obj[]= new Object[3];
		        obj[0] ="vereesh";
		        obj[1]= 72.28f;
		        obj[2]= "gates clg";
		        System.out.println(Arrays.toString(obj));
		        		
		        
		        
		    
		    		
		    
		    

	}

}
