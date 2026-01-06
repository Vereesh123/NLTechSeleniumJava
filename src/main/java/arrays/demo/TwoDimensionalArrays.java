package arrays.demo;

import java.util.Arrays;

public class TwoDimensionalArrays {

	public static void main(String[] args) {
		 // 1 2 3
         // 4 5 6
		 // 7 8 9  (3*3) matrix Print using 2D arrays:
		
		
		int i[][] = new int[3][3];
		i[0][0]= 1;
		i[0][1]= 2;
		i[0][2]= 3;
		 
		i[1][0]= 4;
		i[1][1]= 5;
		i[1][2]= 6;
		
		i[2][0]= 7;
		i[2][1]= 8;
		i[2][2]= 9;
		
//		System.out.println(i[0][0]);
//		System.out.println(i[0][1]);
//		System.out.println(i[0][2]);
//		System.out.println(i[1][0]);
//		System.out.println(i[1][1]);
//		System.out.println(i[1][2]);
//		System.out.println(i[2][0]);
//		System.out.println(i[2][1]);
//		System.out.println(i[2][2]);
//		System.out.println("Tota size:"+(i.length));
//		System.out.println("Highest Index:" +(i.length-1));
		
//		 for(int a=0; a<=i.length-1; a++) {
//			 for(int j=0; j<=i[a].length-1;j++) {
//				 System.out.print(i[a][j] + " ");
//			 }
//			 System.out.println();
//		 }
		     
		       // for 2D arrays we use: Arras.deepToString(); Method:
	           //  System.out.println(Arrays.deepToString(i));
		
		   // for-each loop: for 2D arrays:
		
		    for(int[] row:i ) {
		    	System.out.println(Arrays.toString(row));
		    }
		    
		    System.out.println("+++++++++++++++++++++++++++++!!");
		    
		    int x[][]= {{10,20,30},{40,50,60},{70,80,90}};
		    for(int j=0; j<=x.length-1; j++) {
		    	
		    	for(int k=0; k<x[j].length;k++) {
		    		System.out.print(x[j][k] + " ");
		    	}
		    	System.out.println();
		    }
		
		
		
		      
		
	}

}
