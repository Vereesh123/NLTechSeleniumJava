package practicalTopCastingExample;

public class EdgeDriver implements WebDriver {
	public EdgeDriver() {
		System.out.println("Launch the Edge Dirver");
	}
	@Override
	public void get(String url) {
		System.out.println("ED- Get Method");
		}

	@Override
	public String getTitle() {
		System.out.println("ED- Get Title Method");
		return "Amazon";
	}

	@Override
	public void findElement(String ele) {
		System.out.println("ED- Find Element Method:" +ele);
	 }

	@Override
	public void close() {
		System.out.println("ED- Close Method");
		
	}

	@Override
	public void click(String ele) {
		System.out.println("CD- Click the Element:" +ele);
		
	}

	@Override
	public void sendKeys(String ele, String text) {
		System.out.println("ED- Enter text:" +ele + text);
		
	}

}
