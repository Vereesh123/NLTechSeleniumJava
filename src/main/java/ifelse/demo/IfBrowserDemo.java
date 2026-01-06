package ifelse.demo;

public class IfBrowserDemo {

	public static void main(String[] args) {
		//Multi Browser cross browser testing:
		//Automation use cases for if condition:
		//Compare 2 numeric values ==, for String comparison you have to use .equlas():
		
		String browser = "opera";
		if(browser.equals("chrome")) {
			System.out.println("Launch all automation in chrome browser");
		}
		if(browser.equals("opera")) {
			System.out.println("Launch all automation in opera browser");
		}
		if(browser.equals("firefox")) {
			System.out.println("Launch all automation in firefox browser");
		}
		if(browser.equals("google")) {
			System.out.println("Launch all automation in google browser");
		}
		if(browser.equals("safari")) {
			System.out.println("Launch all automation in safari browser");
		}
		else {
			System.out.println("Browser not defined correctly");
		}
		// Here the output we get the exact value and else statement also:this is not the correct one.
		
		System.out.println("==================================");
		
		String browserone = "edge";
		if(browserone.equals("chrome")) {
			System.out.println("Launch all automation in chrome browser");
		}
		else if(browserone.equals("edge")){
			System.out.println("Launch all automation in edge browser");
		}
		
		else if(browserone.equals("opera")) {
			System.out.println("Launch all automation in opera browser");
		}
		else if(browserone.equals("google")) {
			System.out.println("Launch all automation in opera browser");
		}
		else{
			System.out.println("Browser is not defined correctly");

		}
	}

}
