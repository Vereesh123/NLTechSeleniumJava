package loops.demo.com;

public class WhileLoopDemo {

	public static void main(String[] args) {
		
		//1st type:// Dead code concepts/Unreachable Code.
		
//		while(true) {
//			System.out.println("Hello Java");
//		}
		//	System.out.println("Bye Java"); // Unreachable code: It is not required to print the statement.
          
		
		//2nd Type for While Loop:
		
//		int i=1;
//		while (i<=10) {
//			System.out.println(i); //i<=1, i<=2, i<=3, i<=4, i<=5, i<=6, i<=7, i<=8, i<=9, i<=10.
//			i++;       //increment missing so: Infinte loop happened.
//			}
		
		//3rd Type: While Loop:
//		int t =1;
//		while (t<=10) {
//			System.out.println(t);
//			//t++;
//			if(t==5) {
//				System.out.println("T is equal to 5!!!!");
//				break;
//			}
//			t++;
//			
	//	} 
		
		         //4th Type: Division for While Loop:
		
//		         int i = 1;
//		         while (i<=10) {
//		        	 System.out.println(i);
//		        	 if(i % 2 == 0) {
//		        		 System.out.println(i+ "Value is divisible..!!");
//		        	 }
//		        	 else {
//		        		 System.out.println(i+ "value is not divisible..!");
//		        	 }
//		        	 i++;
//					
//				} 
		      
		            
		            //6th Type: Even and Odd number for While Loop:
		             int i = 1;
		             while (i<=10) {
		            	 System.out.println(i);
		            	 if(i% 2 == 0) {
		            		 System.out.println(i+ "The number is even..!!"); 
		            	 }
		            	 else {
		            		 System.out.println(i+ "The number is odd...!!!"); 
		            	 }
		            	 i++;
						
					}
		 

	}

}
