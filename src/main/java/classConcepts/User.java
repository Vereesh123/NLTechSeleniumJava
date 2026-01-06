package classConcepts;

public class User {
	String name;
	int age;
	String city;

	public static void main(String[] args) {
		User u1 = new User();
		u1.name = "vereesh";
		u1.age = 25;
		u1.city = "Gooty";
		
		User u2 = new User();
		u2.name = "Akhila";
		u2.age = 24;
		u2.city = "Kurnool";
		
		User u3 = new User();
		u3.name = "Praveen";
		u3.age = 23;
		u3.city = "Nandyala";
		
		User u4 = new User();
		u4.name =  "Nishanth";
		u4.age = 19;
		u4.city = "UKD";
		
		System.out.println("NAME:" +u1.name+", AGE:" +u1.age+",CITY:" +u1.city);
		System.out.println("NAME:" +u2.name+", AGE:" +u2.age+",CITY:" +u2.city);
		System.out.println("NAME:" +u3.name+", AGE:" +u3.age+",CITY:" +u3.city);
		System.out.println("NAME:" +u4.name+", AGE:" +u4.age+",CITY:" +u4.city);
		
		System.out.println();
		
		u1=u2;
		System.out.println("NAME:" +u1.name+", AGE:" +u1.age+",CITY:" +u1.city);
		System.out.println("NAME:" +u2.name+", AGE:" +u2.age+",CITY:" +u2.city);
		System.out.println("NAME:" +u3.name+", AGE:" +u3.age+",CITY:" +u3.city);
		System.out.println("NAME:" +u4.name+", AGE:" +u4.age+",CITY:" +u4.city);
		System.out.println();
		
		u2=u3;
		System.out.println("NAME:" +u1.name+", AGE:" +u1.age+",CITY:" +u1.city);
		System.out.println("NAME:" +u2.name+", AGE:" +u2.age+",CITY:" +u2.city);
		System.out.println("NAME:" +u3.name+", AGE:" +u3.age+",CITY:" +u3.city);
		System.out.println("NAME:" +u4.name+", AGE:" +u4.age+",CITY:" +u4.city);
		System.out.println();
		
		u3=u4;
		System.out.println("NAME:" +u1.name+", AGE:" +u1.age+",CITY:" +u1.city);
		System.out.println("NAME:" +u2.name+", AGE:" +u2.age+",CITY:" +u2.city);
		System.out.println("NAME:" +u3.name+", AGE:" +u3.age+",CITY:" +u3.city);
		System.out.println("NAME:" +u4.name+", AGE:" +u4.age+",CITY:" +u4.city);
		System.out.println();
		
		u4=u1;
		System.out.println("NAME:" +u1.name+", AGE:" +u1.age+",CITY:" +u1.city);
		System.out.println("NAME:" +u2.name+", AGE:" +u2.age+",CITY:" +u2.city);
		System.out.println("NAME:" +u3.name+", AGE:" +u3.age+",CITY:" +u3.city);
		System.out.println("NAME:" +u4.name+", AGE:" +u4.age+",CITY:" +u4.city);

	}

}
