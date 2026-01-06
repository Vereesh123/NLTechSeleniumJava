package practicalTopCastingExample;

import fucntionsConcept.Testing;

public class AmazonTest {

	
	//How to write the cross browser logic?
	static WebDriver driver;
	public static void main(String[] args) {
		
//		ChromeDriver chrme = new ChromeDriver();
//		chrme.get("https://www.google.com/");
//		String title =chrme.getTitle();
//		System.out.println(title);
//		
//		
//		chrme.close();
//		chrme.click("Element");
//		chrme.findElement("Element");
//		chrme.sendKeys("Elmenet", null);
 
		// Now Manager asking run it in Edge & Chrome driver also: for that u need to Comment Chrome driver.
		 
//		FirefoxDriver fis  = new FirefoxDriver();
//		fis.get("https://www.google.com/");
//		String title =fis.getTitle();
//		System.out.println(title);
//		
//		fis.close();
//		fis.click("Element");
//		fis.findElement("Element");
		
		//So for that every time you need to change these multiple browsers, it will take long time and running it
		 // It works only single browser time.
		
		//SOlution: You need to do TopCasting:
		
//		WebDriver driver = new ChromeDriver(); // Parent class reference to Child class Object.
//		    driver= new ChromeDriver();
//		    driver= new EdgeDriver();
//		    driver = new FirefoxDriver();
		
		String browser = "firefox";
		switch (browser) {
		case "chrome":
			driver= new ChromeDriver();
			break;
		case "edge":
			driver= new EdgeDriver();
			break;
			
		case "firefox":
			driver= new FirefoxDriver();
			break;
		default:
			System.out.println("Invalid Browser!!!");
			break;
		}
		    
		    driver.get("https://www.google.com/");
		    String title = driver.getTitle();
		    System.out.println(title);
		    
		    driver.close();
		    driver.click("Element");
		    driver.findElement("Element");
		    //Now how to do the cross browser testing?
		    
		    //Total Topics:1. Cross browser testing.
		                 //  2. Parallal Testing, New Webdriver introduced.
		    		
	}

}
