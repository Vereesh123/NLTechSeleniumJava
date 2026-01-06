package practicalTopCastingExample;

public class ChromeDriver implements WebDriver {

	  public ChromeDriver() {
		  System.out.println("Launch the Chrome Dirver");
	  }
	@Override
	public void get(String url) {
		System.out.println("CD- Get Method");
		}

	@Override
	public String getTitle() {
		System.out.println("CD- Get Title Method");
		return "Amazon";
	}

	@Override
	public void findElement(String ele) {
		System.out.println("CD- Find Element Method:" +ele);
	 }

	@Override
	public void close() {
		System.out.println("CD- Close Method");
		
	}

	@Override
	public void click(String ele) {
		System.out.println("CD- Click the Element:" +ele);
		
	}

	@Override
	public void sendKeys(String ele, String text) {
		System.out.println("CD- Enter text:" +ele + text);
		
	}

}
