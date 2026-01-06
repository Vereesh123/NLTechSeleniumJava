package switchconcepts.demo;

public class SwitchCaseConcepts {

	public static void main(String[] args) {
	     //first switch case concept.
		 // Allowed datatypes for switch case: byte, short, int, String & char.
//		String browser = "chrome";
//	     switch (browser) {
//		case "chrome":
//			System.out.println("All automation launch in chrome browser");
//			
//			break;
//		case "edge":
//			System.out.println("All automation launch in edge browser");
//			
//			break;
//		case "opera":
//			System.out.println("All automation launch in opera browser");
//			
//			break;
//		case "safari":
//			System.out.println("All automation launch in safari browser");
//			
//			break;
//		case "firefox":
//			System.out.println("All automation launch in firefox browser");
//			
//			break;
//
//		default:
//			System.out.println("Browsers are not defined correctly");
//			break;
//		}
	     
	     System.out.println("================================!!!!!");
	     
	       //Switch method =>2
	      //The browser value should be Capital or small how to define it.
	      // Using toLowerCase(), toUpperCase() methods.
	     
//	     String browser = "OPERA";
//	     switch (browser.toLowerCase()) {    //toUpperCase()
//		case "chrome":
//			System.out.println("All automation launch in chrome browser");
//			
//			break;
//		case "edge":
//			System.out.println("All automation launch in edge browser");
//			
//			break;
//		case "opera":
//			System.out.println("All automation launch in opera browser");
//			
//			break;
//		case "safari":
//			System.out.println("All automation launch in safari browser");
//			
//			break;
//		case "firefox":
//			System.out.println("All automation launch in firefox browser");
//			
//			break;
//
//		default:
//			System.out.println("Browsers are not defined correctly");
//			break;
//		}
	     
	        System.out.println("=====================================");
	        //Switch case method: Type 3.
	        // Gave some spaces before and after the browser variable.
	        //using trim():
	        
//	            String browser = "    OperA    ";
//		     
//		     switch (browser.toLowerCase().trim()) {    //toUpperCase()
//			case "chrome":
//				System.out.println("All automation launch in chrome browser");
//				
//				break;
//			case "edge":
//				System.out.println("All automation launch in edge browser");
//				
//				break;
//			case "opera":
//				System.out.println("All automation launch in opera browser");
//				
//				break;
//			case "safari":
//				System.out.println("All automation launch in safari browser");
//				
//				break;
//			case "firefox":
//				System.out.println("All automation launch in firefox browser");
//				
//				break;
//
//			default:
//				System.out.println("Browsers are not defined correctly");
//				break;
//			}
	        
	            System.out.println("Switch case negative scenarios");
	             //If browser variable is given this like " ch rome, c h r o m e, chrom , hrome etc.
	             // These type of cases are not handled because these are human mistakes not a code logic.
	            
//	   	     String browser = "O  P E R A";
//		     switch (browser.toLowerCase()) {    //toUpperCase()
//			case "chrome":
//				System.out.println("All automation launch in chrome browser");
//				
//				break;
//			case "edge":
//				System.out.println("All automation launch in edge browser");
//				
//				break;
//			case "opera":
//				System.out.println("All automation launch in opera browser");
//				
//				break;
//			case "safari":
//				System.out.println("All automation launch in safari browser");
//				
//				break;
//			case "firefox":
//				System.out.println("All automation launch in firefox browser");
//				
//				break;
//
//			default:
//				System.out.println("Browsers are not defined correctly");
//				break;
//			}
	            
	            //Switch case Month & Year concept.
	             String month = "AUGUST";
	             int year = 2025;
	             switch (month.toLowerCase()) {
				case "january":
					System.out.println("Your month is:" +month+",Has 31 days");
					if(year%2 == 0) {
						System.out.println(+year+" is even year");
					}
					else{
						System.out.println(+year+ " is odd year");
						
					}
				     break;
				     
				case "february":
					System.out.println("Your month is:" +month+",Has 28 days");
					if(year%2 == 0) {
						System.out.println(+year+" is even year");
					}
					else{
						System.out.println(+year+ " is odd year");
						
					}
				     break;
				     
				case "march":
					System.out.println("Your month is:" +month+",Has 31 days");
					if(year%2 == 0) {
						System.out.println(+year+" is even year");
					}
					else{
						System.out.println(+year+ " is odd year");
						
					}
				     break;
				case "april":
					System.out.println("Your month is:" +month+",Has 30 days");
					if(year%2 == 0) {
						System.out.println(+year+" is even year");
					}
					else{
						System.out.println(+year+ " is odd year");
						
					}
				     break;
				case "may":
					System.out.println("Your month is:" +month+",Has 31 days");
					if(year%2 == 0) {
						System.out.println(+year+" is even year");
					}
					else{
						System.out.println(+year+ " is odd year");
						
					}
				     break;
				case "July":
					System.out.println("Your month is:" +month+",Has 31 days");
					if(year%2 == 0) {
						System.out.println(+year+" is even year");
					}
					else{
						System.out.println(+year+ " is odd year");
						
					}
				     break;
				case "august":
					System.out.println("Your month is:" +month+",Has 31 days");
					if(year%2 == 0) {
						System.out.println(+year+" is even year");
					}
					else{
						System.out.println(+year+ " is odd year");
						
					}
				     break;

				default:
					System.out.println("Year and Month are not defined correctly");
					break;
				}
	}

}
