package JavaSessions;

import java.util.ArrayList;
import java.util.Arrays;

public class SwitchCaseConcepts {

	public static void main(String[] args) {
		 //static Arrays: With the help of new Keyword:
		
		int i[]= new int[20];
		i[0]= 10;
		i[1]= 20;
		i[2]= 30;
		i[3]= 40;
		i[10]= 50;
		i[15]= 200;
		i[18]= 150;
		
		System.out.println("Highest Index:"+(i.length-1));
		System.out.println("Total length:"+(i.length));
		System.out.println(i[0]);
		System.out.println(i[1]);
		System.out.println(i[2]);
		System.out.println(i[3]);
		System.out.println(i[4]); //default values=0;
		System.out.println(i[5]); //default values=0;
		System.out.println(i[6]); //default values=0;
		System.out.println(i[7]); //default values=0;
		System.out.println(i[8]); //Default values=0;
		System.out.println(i[9]); //default values=0;
		System.out.println(i[10]);
		System.out.println(i[15]);
		System.out.println(i[18]);
		
		System.out.println("+++++++++++++++++++++++++++++++++++!!!!");
		
		int x[]= new int[6];
		x[0]= 11;
		x[1]= 12;
		x[2]= 13;
		x[3]= 14;
		x[4]= 15;
		x[5]= 16;
		//x[6]= 17;
		System.out.println("Highest Index:" +(x.length));
		System.out.println("Total size:" +(x.length-1));
		
		for(int a=0; a<=5; a++) {
			System.out.println(x[a]);
		}
		
		System.out.println();
		
		for(int b=0; b<=x.length-1; b++) {
			System.out.println(x[b]);
		}
		
		System.out.println();
		
		for(int c=0; c<x.length;c++) {
			System.out.println(x[c]);
		}
		
		System.out.println();
		//for-each loop:
		 for(int user:x) {
			 System.out.println(user);
		 }
		 
		  String browser[]= new String[4];
		  browser[0]= "gates";
		  browser[1]= "mpup";
		  browser[2]= "model college";
		  browser[3]= "zphs fort kota";
		  
		  browser[0] = "mpup";
		  browser[1]= "zphs fort kota";
		  browser[3]= "gates";
		  
		  System.out.println(Arrays.toString(browser));
		  
		  System.out.println();
		  
		     Object obj[] = new Object[4];
		     obj[0]= "vereesh";
		     obj[1]= 72.29f;
		     obj[2]= "gates";
		     obj[3]= "Gooty";
		     
		     System.out.println(Arrays.toString(obj));
		     System.out.println();
		     
		     System.out.println("Using array literal for static array:");
		     int j[]= {1,2,3,4};
		     System.out.println("Total length:" +(j.length));
		     System.out.println("Highest Index:" +(j.length-1));
		     
		     System.out.println(j[0]);
		     System.out.println(j[1]);
		     System.out.println(j[2]);
		     System.out.println(j[3]);
		     
		     System.out.println();
		     
		     for(int k=0; k<=3; k++) {
		    	 System.out.println(j[k]);
		     }
		     
		     System.out.println();
		     for(int l=0; l<=j.length-1;l++) {
		    	 System.out.println(j[l]);
		     }
		     
		     System.out.println();
		     for(int m=0; m<j.length;m++) {
		    	 System.out.println(j[m]);
		     }
		     
		     System.out.println();
		     for(int ar:j) {
		    	 System.out.println(ar);
		     }
		     
		     System.out.println();
		     System.out.println(Arrays.toString(j));
		     
		     System.out.println();
		     
		     String browser2[]= {"chrome","edge","opera","safari"};
		     System.out.println(Arrays.toString(browser2));
		     
		     // Two Dimensional Static Arrays:
		     // With new & ArrayLiterals:
		     
		       //1 2 3
		       //4 5 6
		       //7 8 9 (3*3)matrix 
		     
		     int p[][] = new int[3][3];
		     p[0][0]=1;
		     p[0][1]=2;
		     p[0][2]=3;
		     
		     p[1][0]=4;
		     p[1][1]=5;
		     p[1][2]=6;
		     
		     p[2][0]=7;
		     p[2][1]=8;
		     p[2][2]=9;
		     
		     System.out.println("Total size:" +(p.length));
		     System.out.println("Highest Index:" +(p.length-1));
		     
		    // System.out.println(Arrays.toString(p));
		    // System.out.println(Arrays.deepToString(p));
		     
		     for(int g=0; g<=2;g++) {
		    	 for(int h=0; h<=2;h++) {
		    		 System.out.print(p[g][h] + " ");
		    	 }
		    	 System.out.println();
		     }
		     
		     System.out.println();
		     for(int[] row: p) {
		    	 System.out.println(Arrays.toString(row));
		     }
		     
		     System.out.println();
		     //ArrayList Concepts: 1.Raw Type, 2.Generic Array List
		     
		     ArrayList ar = new ArrayList();
		     ar.add(72);
		     ar.add(72.28f);
		     ar.add("vereesh");
		     ar.add("gates");
		     ar.add("gooty");
		     ar.add(789848.88);
		     
		     System.out.println(ar.size());
		     System.out.println(ar);
		     System.out.println(ar.get(3));
		     
		     ar.remove(3);
		     System.out.println("Total size:" +(ar.size()));
		     System.out.println(ar);
		    // System.out.println(ar.get(6));
		     //System.out.println(ar.get(-1));
		     
		     System.out.println("Generic types of Array List:");
		     ArrayList<String> s = new ArrayList<String>();
		     s.add("vereesh");
		     s.add("gates");
		     s.add("tecnics");
		     s.add("credenti");
		     s.add("3748");
		     
		     System.out.println(s.size());
		     //System.out.println(s);
		     
		     for(String user:s) {
		    	 System.out.println(user);
		    	 if(user.contains("tecnics")) {
		    		 System.out.println("The name was found");
		    		 break;
		    		 
		    	 }
		     }
		     
		     System.out.println();
		     
		     ArrayList<Integer> number = new ArrayList<Integer>();
		     number.add(900);
		     number.add(300);
		     number.add(400);
		     number.add(200);
		     System.out.println("Total size of an array:" +(number.size()));
		     
		     for(int v=0; v<number.size(); v++) {
		    	 System.out.println(number.get(v));
		    	 
		     }
		     
		     
	}

}
