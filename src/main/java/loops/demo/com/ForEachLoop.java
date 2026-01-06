package loops.demo.com;

public class ForEachLoop {

	public static void main(String[] args) {
		  //WAP print these pattern:
		
		//1st:   //00 01 02 03  start with: 0,1,2,3  By default index start with =>0.
		   //10 11 12 13 (0->3)=> Length of total rows
		   //20 21 22 23
		   //30 31 32 33  (4*4) table.
		  
//		for(int i=0; i<=3; i++) {  //Outer loop for => Rows.
//			for(int j =0; j<=3; j++) {  // Inner loop for => Column
//				//System.out.println(i+ "" +j); //0+ " +0 ==> 00 the values print vertically: 1st case.
//				//Print(ln)=> print the statement in "NextLine":
//				//System.out.print(i+ "" +j); // Printing the values in Horizontal: 2nd case:
//				System.out.print(i+ "" +j+ " "); // I value concatenate with space.4th case.
//				}
//			    System.out.println(); // Print the statement next line: 3rd case. But i need space.
//		}
		
		//2nd Program:
		
		       // 11 12 13 14
		       // 21 22 23 24
		       // 31 32 33 34
		       // 41 42 43 44   (4*4) Matrix
		
		for (int i =1; i<=4; i++) {
			for(int j=1; j<=4; j++) {
				System.out.print(i+ "" +j+ " ");
			}
			System.out.println();
		}
		
		System.out.println("=========================!!!");
		
		//3rd Program:
		           // 11 12 13
		           // 21 22 23
		           // 31 32 33
		           // 41 42 43  (4*3) Matrix
		
		  for(int i=1; i<=4; i++) {
			  for(int j=1;j<=3; j++) {
				  System.out.print(i+ "" +j+ " ");
			  }
			  System.out.println();
		  }
		

	}

}
