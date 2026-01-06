package JavaSessions;

public class App {
  public static void main(String[] args) {
   
	    //Method1.
	 String browser ="EDGE";
	 
	 if(browser.equalsIgnoreCase("chrome")) {
		 System.out.println("All automation launch in chrome browser only");
	 }
	 if(browser.equalsIgnoreCase("Edge")) {
		 System.out.println("All automation launch in edge browser only");
	 }
	 if(browser.equalsIgnoreCase("OPERA")) {
		 System.out.println("All automation launch in opera only");
	 }
	 if(browser.equalsIgnoreCase("google")) {
		 System.out.println("All automation launch in google only");
	 }
	 else {
		 System.out.println("Your browsers are not defined correctly!!!");
	 }
	  
	 
	         //Method2:
	      System.out.println();
	 
	   String browserName = "chrome";
	   if(browserName.contains("edge")) {
		   System.out.println("All automation launch in edge browser only!!");
	   }
	   else if(browserName.contains("chrome")) {
		   System.out.println("All automation launch in chrome browser only");
	   }
	   else if(browserName.contains("safari")) {
		   System.out.println("All automation launch in safari browser only");
	   }
	   else if(browserName.contains("firefox")){
		   System.out.println("All automation launch in firefox browser only");
	   }
	   else {
		   System.out.println("Your browsers not define correctly!!!!");
	   }
	   
	   System.out.println();
	         //Method3: Switch case:
	   
	   String browserdriver = "chrome";
	   switch (browserdriver) {
	    case "chrome":
		System.out.println("All automation launch in chrome browser only!!");
		break;
	    case "edge":
			System.out.println("All automation launch in edge browser only!!");
			break;
	    case "opera":
			System.out.println("All automation launch in opera browser only!!");
			break;
	    case "firefox":
			System.out.println("All automation launch in firefox browser only!!");
			break;
	    case "google":
			System.out.println("All automation launch in google browser only!!");
			break;
	    case "android":
			System.out.println("All automation launch in android browser only!!");
			break;

	default:
		System.out.println("Your browsers not define correctly!!");
		break;
	    }
	   System.out.println();
	   
	   String browserOne = "      firefox      ";
	   switch (browserOne.toLowerCase().trim()) {
	    case "chrome":
		System.out.println("All automation launch in chrome browser only!!");
		break;
	    case "edge":
			System.out.println("All automation launch in edge browser only!!");
			break;
	    case "opera":
			System.out.println("All automation launch in opera browser only!!");
			break;
	    case "firefox":
			System.out.println("All automation launch in firefox browser only!!");
			break;
	    case "google":
			System.out.println("All automation launch in google browser only!!");
			break;
	    case "android":
			System.out.println("All automation launch in android browser only!!");
			break;

	default:
		System.out.println("Your browsers not defined correctly");
		break;
	    }
	   
	   
	        System.out.println();
	        char ch = 'O';
	        String alpha = String.valueOf(ch);
	        switch (alpha.toLowerCase()) {
			case "a":
				System.out.println("The character is vowel:" +ch);
			   break;
			case "e":
				System.out.println("The character is vowel:" +ch);
			   break;
			case "i":
				System.out.println("The character is vowel:" +ch);
			   break;
			case "o":
				System.out.println("The character is vowel:" +ch);
			   break;
			case "u":
				System.out.println("The character is vowel:" +ch);
			   break;

			default:
				System.out.println("The characters is consonant!!:" +ch);
				break;
			}
	        
	        System.out.println();
	        String month = "JULY";
	        int year = 2025;
	        switch (month.toLowerCase().trim()) {
			case "january":
				  System.out.println("Your month is:" +month+",And it has 31 days");
			       if(year % 2 ==0) {
			       System.out.println("Year is:" +year+", And it is even");
				}
			       else {
			       System.out.println("Year is:" +year+", And it is odd");
					}
	                break;
			case "february":
			      System.out.println("Your month is:" +month+",And it has 28 days");
			      if(year % 2 ==0) {
				  System.out.println("Year is:" +year+", And it is even");
					}
				  else {
				  System.out.println("Year is:" +year+", And it is odd");
					}
			        break;
			case "march":
				  System.out.println("Your month is:" +month+",And it has 31 days");
				  if(year % 2 ==0) {
				  System.out.println("Year is:" +year+", And it is even");
				  }
				  else {
				   System.out.println("Year is:" +year+", And it is odd");
					}
				  break;
				
				 case "april":
					   System.out.println("Your month is:" +month+",And it has 30 days");
					   if(year % 2 ==0) {
					   System.out.println("Year is:" +year+", And it is even");
							}
						else {
						System.out.println("Year is:" +year+", And it is odd");
						   }
						break;
				 
				 case "may":
					   System.out.println("Your month is:" +month+",And it has 31 days");
					   if(year % 2 ==0) {
					   System.out.println("Year is:" +year+", And it is even");
								}
						else {
						System.out.println("Year is:" +year+", And it is odd");
							}
						break;
				 
			     case "june":
					   System.out.println("Your month is:" +month+",And it has 30 days");
						if(year % 2 ==0) {
						System.out.println("Year is:" +year+", And it is even");
						}
						else {
						System.out.println("Year is:" +year+", And it is odd");
							}
						break;
				 
				 case "july":
					   System.out.println("Your month is:" +month+",And it has 31 days");
						if(year % 2 ==0) {
						System.out.println("Year is:" +year+", And it is even");
						}
						else {
						System.out.println("Year is:" +year+", And it is odd");
							}
							break;
				
			    case "august":
					  System.out.println("Your month is:" +month+",And it has 31 days");
					  if(year % 2 ==0) {
					  System.out.println("Year is:" +year+", And it is even");
							}
							else {
							System.out.println("Year is:" +year+", And it is odd");
								 }
								break;
				
			     case "september":
					   System.out.println("Your month is:" +month+",And it has 30 days");
						if(year % 2 ==0) {
						System.out.println("Year is:" +year+", And it is even");
								}
						else {
						System.out.println("Year is:" +year+", And it is odd");
							}
							break;

			       default:
				        System.out.println("Month & Year not defined correctly!!");
				        break;
	        }
	        
	        System.out.println();
	        
	        boolean flag = true;
	        boolean flag1 = false;
	        boolean flag2 =false;
	        boolean flag3 = true;
//	        if(flag && flag1 && flag2 && flag3) {
//	        	System.out.println("Hello Java");
//	        }
	        if(flag || flag1 || flag2 || flag3) {
	        	System.out.println("Hello Java");
	        }
	        else {
	        	System.out.println("Bye Java");
	        }
	        
	        System.out.println();
	        char small ='a';
	        char large = 'B';
	        char numeric = '9';
	        
	        System.out.println(small);
	        System.out.println(large);
	        System.out.println(numeric);
	        
	        System.out.println(small+0);
	        System.out.println(large+0);
	        System.out.println(numeric+0);
	        
	        System.out.println(small+large);
	        System.out.println(small+large+numeric);
	        
	        System.out.println((short) small);
	        System.out.println((byte)small);
	        
			
										
	   
	   		
  }
}
