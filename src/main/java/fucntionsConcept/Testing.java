package fucntionsConcept;

public class Testing {  //Method Overloading; static binding, static polymorophism & compiletime polymorphism;
	
	public void test() {
		System.out.println("Testing method!");
	}
	public void test(int i) {
		System.out.println("Testing method:" +i);
	}
	public void test(String str) {
		System.out.println("Testing method:" +str);
	}
	public void test(int i, String str) {
		System.out.println("Testing method:" +i+ " " +str);
	}
	public void test(String str, int i) {
		System.out.println("Testing method:" +str+ " " +i);
	}
	public void test(int i, double d) {
		System.out.println("Testing method:" +i+ " " +d);
		
	}

	public static void main(String[] args) {
		Testing tes = new Testing();
		tes.test();
		tes.test(3000);
		tes.test("vereesh");
		tes.test(2500, "praveen");
		tes.test("akhila", 5000);
		tes.test(72, 789399.994884);
		
	}

}
