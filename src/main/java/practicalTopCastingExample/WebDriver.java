package practicalTopCastingExample;

public interface WebDriver {
	
	public void get(String url);
	public String getTitle();
	public void findElement(String ele);
	public void close();
	public void click(String ele);
	public void sendKeys(String ele, String text);

}
