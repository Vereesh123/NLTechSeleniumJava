package fucntionsConcept;

public class Browser {
	  
	public boolean lanuchBrowser(String browserName) {
		  String browser = "edge";
		  Boolean bo = false;
		  switch (browserName.toLowerCase().trim()) {
		  
		case "chrome":
			System.out.println("Launch all automation in chrome browser");
			bo = true;
			//return true;
			
			break;
			
		case "edge":
			System.out.println("Launch all automation in edge browser");
			bo =true;
			break;
			//return true;
		case "google":
			System.out.println("Launch all automation in chrome browser");
			bo = true;
			break;
			//return true;
		case "safari":
			System.out.println("Launch all automation in chrome browser");
			bo = true;
			break;
			//return true;
		case "opera":
			System.out.println("Launch all automation in chrome browser");
			break;
			//return true;

		default:
			System.out.println("Browser drivers are not defined!!!");
			break;
		}
		return bo;
		  
	}

	public static void main(String[] args) {
		Browser driver = new Browser();
		boolean flag = driver.lanuchBrowser("chromekk");
		System.out.println("Name of the driver is:" +flag);
		

	}

}
