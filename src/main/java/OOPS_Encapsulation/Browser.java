package OOPS_Encapsulation;

public class Browser {  // 1. Public methods are accessible anywhere in the package.
	                    // 2. If methods are private?
	                      //Solution: All private methods call in the public methods.
	public void launchBrowser() {
		System.out.println("Launch Browser");
		checkBrowserVerison();
		checkOsCompatability();
		checkRam();
	}
	private void checkOsCompatability() {
		System.out.println("checking os");
	}
	private void checkRam() {
		System.out.println("checking RAm");
	}
	private void checkBrowserVerison() {
		System.out.println("check browser version");
	}

	public static void main(String[] args) {
		
		Browser b = new Browser();
		b.launchBrowser();
		b.checkBrowserVerison();
		b.checkOsCompatability();
		b.checkRam();

	}

}
