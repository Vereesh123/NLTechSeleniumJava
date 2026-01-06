package OOPS_AbstractClass;

public class WebTest {

	public static void main(String[] args) {
//		LoginPage lp = new LoginPage(); //LoginPage class no constructor,so checking parent class and called.
//		lp.title();
//		lp.url();
//		lp.defaultLoadingTime();
//		lp.doLogin("Admin", "admin");
//		Page.footers();
//		LoginPage.footers();
//		lp.displayLogo();
//		System.out.println(lp.price); //If both parent & child class has same variables, preference is given by the Child class.
//                                       //Not the concept overriding variables.
//		
//		System.out.println("******************With TopCasting**************************");
//	     
//		Page page = new LoginPage(); //parent class reference to child class object.
//		page.title();  //Overidden Methods will be called.
//		page.url();
//		page.displayLogo();
//		page.defaultLoadingTime();
//		Page.footers();
		//page.doLogin(); //It is individual method for LoginPage, so reference variable is failing.
		
		//DownCasting:
		//LoginPage lPage= new Page(); Not allowed in abstract class also:=> ANy where in the java Down casting is not allowed.
		// INterview Question: can i achieve 100% abstraction is abstract class?
		                     //Commenting non abstract methods=> Means 100% possible.
		                     //If i commenting abstract methods=> Means 0% abstraction. => We can [0% - 100%]	
		   //When Interface & abstract classes are using?
		   //When You don't know any of the logic, then we use or whenever achieve the multiple inheritance we use Interface.
		
		//System.out.println("*****Constructors Execution***********************"); first do the child class testing & create Parent class also.
		    //LoginPage lp = new LoginPage(10); //By default Parent class const & Child Class 1 param cons.. called.
		     LoginPage lp = new LoginPage(10,20); //By default Parent class const & Chilc Class 1 param cons.. called.
		     
		
	}

}
