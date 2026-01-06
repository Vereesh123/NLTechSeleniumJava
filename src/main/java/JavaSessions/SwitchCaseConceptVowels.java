package JavaSessions;

public class SwitchCaseConceptVowels {

	public static void main(String[] args) {
		
//       //Allowed datatypes for switch==> byte, short, int, String & char//
//	   //a, e, i, o ,u => vowels & rest are consonants.
//		
//		char ch = 'E';   // Negative case so we dont directly convert to string like tolowercase();//
//		String alpha = String.valueOf(ch);
//		switch (alpha.toLowerCase()) {                        //for this we need to write
//		case "a":
//			System.out.println("Your character is vowel:" +ch);
//			break;
//			
//		case "e":
//			System.out.println("Your character is vowel:" +ch);
//			break;
//			
//		case "i":
//			System.out.println("Your character is vowel:" +ch);
//			break;
//			
//		case "o":
//			System.out.println("Your character is vowel:" +ch);
//			break;
//			
//		case "u":
//			System.out.println("Your character is vowel:" +ch);
//			break;
//
//		default:
//			
//			System.out.println("Your character is consonant:" +ch);
//			break;
//		}
//		
		
		String month = "march";
		int year = 2023;
		switch (month.toUpperCase()) {
		case "JANUARY":
			System.out.println("Your month is:" +month+",and it has 31 days");
			if(year%2 == 0) {
				System.out.println(+year+" and it is even");
			}
			else {
				System.out.println(+year+" and it is odd");
			}
			
			break;

		case "MARCH":
			System.out.println("Your month is:" +month+",and it has 31 days");
			if(year%2 == 0) {
				System.out.println(+year+" and it is even");
			}
			else {
				System.out.println(+year+" and it is odd");
			}
			
			break;

		default:
			System.out.println("Month and Year not defined correctly");
			break;
		}
		

	}

}
