package practicalTopCastingExample;

public class FirefoxDriver implements WebDriver {
 
	public FirefoxDriver() {
		System.out.println("Launch the Firefox Dirver");
	}
	@Override
	public void get(String url) {
		System.out.println("CD- Get Method");
		}

	@Override
	public String getTitle() {
		System.out.println("FD- Get Title Method");
		return "Amazon";
	}

	@Override
	public void findElement(String ele) {
		System.out.println("FD- Find Element Method:" +ele);
	 }

	@Override
	public void close() {
		System.out.println("FD- Close Method");
		
	}

	@Override
	public void click(String ele) {
		System.out.println("FD- Click the Element:" +ele);
		
	}

	@Override
	public void sendKeys(String ele, String text) {
		System.out.println("FD- Enter text:" +ele + text);
		
	}
}
