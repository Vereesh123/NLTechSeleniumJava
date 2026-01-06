package OOPS_AbstractClass;

public class LoginPage extends Page {

	int price = 900;// calling same variable here also: Result: giving child class variable price.
	@Override
	public void title() {
		System.out.println("Login Page Method");
		}

	@Override
	public void url() {
		System.out.println("Login Page Url");
		}
	@Override
	public void defaultLoadingTime() {
		System.out.println("LoginPageLoading time is 5 sec");
	}
	
	public void doLogin(String un, String pass) {   //Own Individual method for LoginPage.
		System.out.println("Login using username:" +un +" " +pass);
	}
	//System.out.println("*************Constructors Topic****************")
	
	public LoginPage() { //How about LoginPage class have also constructor? First Parent class constructor will call then & Child constructor class called.
		System.out.println("Child class default constructor");
	}
	public LoginPage(int i) {
		System.out.println("Child LoginPage class 1 Parame. const..." +i);
	}
	public LoginPage(int i, int j) { // By default "super" created here.
		  super(10); // Referring to its super class[Parentclass] default constructors.=> So its going again & again default constructor.
		System.out.println("Child LoginPage class 2 Parame. const..." +i +j);
	}
               //Note: "Super" helps to call parent class constructor.
}
