package switchconcepts.demo;

public class SwitchCharConcept {

	public static void main(String[] args) {
		
		//find vowels a,e,i,o, u and rest consonants.
		
//                char ch = 'u';
//		        switch (ch) {
//		        case 'a':
//		        	System.out.println("Your character is vowel:" +ch);
//                    break;
//		        case 'e':
//		        	System.out.println("Your character is vowel:" +ch);
//                    break;
//		        case 'i':
//		        	System.out.println("Your character is vowel:" +ch);
//                    break;
//		        case 'o':
//		        	System.out.println("Your character is vowel:" +ch);
//                    break;
//		        case 'u':
//		        	System.out.println("Your character is vowel:" +ch);
//                    break;
//
//		         default:
//		        	 System.out.println("Rest of the letters are consonants..");
//			     break;
//		}
		
		   System.out.println("==========================..!!");
		    //if character variable declared as "A" and the value is 'a'.
		   // We need to convert it into string varibale.
		    // Not applicable toLowerCase()/ toUpperCase(); and also change the case values to string "".
		   
//		   char ch = 'I';
//		   String alpha = String.valueOf(ch);
//	        switch (alpha.toLowerCase()) {
//	        case "a":
//	        	System.out.println("Your character is vowel:" +ch);
//               break;
//	        case "e":
//	        	System.out.println("Your character is vowel:" +ch);
//               break;
//	        case "i":
//	        	System.out.println("Your character is vowel:" +ch);
//               break;
//	        case "o":
//	        	System.out.println("Your character is vowel:" +ch);
//               break;
//	        case "u":
//	        	System.out.println("Your character is vowel:" +ch);
//               break;
//
//	         default:
//	        	 System.out.println("Rest of the letters are consonants..");
//		     break;
//	}
		  System.out.println("==================...!!");
		   //Char concepts 3: Using Assinync table
		   //a-z => range from 97-122:
		    //A-Z => range from 65-90:
		    //0-9 => range from 48-57:
		  
//		    char ch = 'A';
//		    switch (ch) {
//			case 65:
//				System.out.println("Your character is vowel:" +ch);
//				
//				break;
//			case 66:
//				System.out.println("Your character is vowel:" +ch);
//				
//				break;
//
//
//			default:
//			System.out.println("Your character is vowel:");
//				break;
//			}
//		  int a =200;
//		  int b = 300;
//		  
//		  String x = "Hello";
//		  String y = "Selenium";
//		  
//		  float f = 21.5f;
//		  double d = 22.99;
		  
		  char ch = 'A';   //We perform all the mathematic opetations because these are directly coming from numeric family.
		  char ch1 ='$';
		  char ch2 = 'B';
		  
		  char ch3 = '1';
		  char ch4 = '2';
		  char ch5 = 'b';
		  
		  System.out.println(ch);
		  System.out.println(ch1);
		  System.out.println(ch2);
		  System.out.println(ch3);
		  System.out.println(ch4);
		  
		  System.out.println(ch+ch1+ch2+ch3+ch4);
		  
		  //1st way to find ASCII value of any char.
		  System.out.println(ch+0);
		  System.out.println(ch1+0);
		  System.out.println(ch2+0);
		  System.out.println(ch3+0);
		  System.out.println(ch4+0);
		  
		  
		  System.out.println('a' + 'A');
		  System.out.println("Hello" +"World" +ch1+ch2);
		  System.out.println(ch1+ch2+ "Hello" +"World");
		  System.out.println("Hello" + "World" +ch3+ch4);
		  System.out.println(ch3+ch4+ "Hello" +"World");
		  System.out.println("Hello" +"World" +(ch3+ch4));
//		  System.out.println(ch+a+b);
//		  System.out.println(ch1+a+b);
//		  System.out.println(ch+ch1);
//		  
//		  System.out.println(a+b);
//		  System.out.println(a+b+x+y);
//		  System.out.println(x+y+a+b);
//		  System.out.println(x+y+a+b+ch+ch1);
//		  System.out.println(x+y+(a+b)+ch+ch1);
//		  
//		  System.out.println(a+b+f+d+x+y+ch+ch1);
//		  System.out.println(x+ch);
//		  
//		  boolean flag = true;
//		  System.out.println(flag+x+y);  //true+hello+selenium=>truehelloselenium.
//		  
//		   int totalAmount = 2000;
//		   int bill = 350;
//		   int finalBill = totalAmount+bill;
//		   
//		   System.out.println("Your total bill is:" +totalAmount);
//		   System.out.println("Your pending amount is:" +bill);
//		   System.out.println("Total Amount is:" +totalAmount+",Pending bill is:" +bill );
//		   System.out.println("Your final bill amount is:" +totalAmount +bill);
//		   System.out.println("Your final bill amount is:" +(totalAmount +bill));
//		   System.out.println("Your final bill amount is:" +finalBill);
//		   
//		   System.out.println(10+20+30+"Hello"+"world");
//		   System.out.println("Hello"+"world" +10+20+30);
//		   System.out.println("Hello"+"world" +(10+20+30));
		  
		  //2nd Way: Typecasting. Converting one type of data type into anothet data type.
//		  System.out.println((byte)ch5);
//		  System.out.println((char)97);
//		  System.out.println((char)65);
//		  System.out.println((char)57);
		  
		  System.out.println("====================");
		  
//		  char rh ='a';
//		  char th = 'b';
//		  int i = 100;
//		  System.out.println(rh+th+i);
		  
		  char tr = 'a';
		  char tr1 = 'A';
		  char tr2 = '1';
		  System.out.println(tr);
		  System.out.println(tr1);
		  System.out.println(tr2);
		  
		  System.out.println(tr+0);
		  System.out.println(tr1+0);
		  System.out.println(tr2+0);
		  
		  System.out.println(tr+tr1+tr2+"Hello" + "Selenium");
		  System.out.println("Hello" +"Selenium" +"Java" +tr +tr1 +tr2);
		  System.out.println("Hello" +"Selenium" +"Java" +(tr +tr1 +tr2));
		  
		  
		  
		 

	}

}
