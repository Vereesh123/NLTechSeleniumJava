package exceptionHandling;

public class DriverFactory {

	public static void main(String[] args) {
		String browser = "hhjh";
		switch (browser) {
		case "chrome":
			System.out.println("Launch all script on chrome");
			break;
		case "edge":
			System.out.println("Launch all script on edge");
			break;
		case "firefox":
			System.out.println("Launch all script on firefox");
			break;
		

		default:
			throw new MyException("INVALID BROWSER"); // as soon as you want find browser not correct.
			//break;
		}
		
		System.out.println("Closing the browser:" +browser); //Why to closing the browser, if it is not working.?if browser nt correcrtly defined.
              //so for that my own customize exception.
	}

}
