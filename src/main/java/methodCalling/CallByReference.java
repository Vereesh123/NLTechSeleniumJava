package methodCalling;

public class CallByReference {
	
	public void sendMail() {
		System.out.println("Send Mail method");
		
		
	}
	public void signUp() {
		System.out.println("Sign Up the Page");
	}
	public static void getMail(CallByReference ca) {
		System.out.println("Get a Mail method");
		ca.sendMail();
		
	}
	public static void signOut() {
		System.out.println("Sign Out the page");
	}

	public static void main(String[] args) {
		CallByReference cu = new CallByReference();
		
		getMail(cu);
		
		

	}

}
