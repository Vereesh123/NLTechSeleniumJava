package OOPS_Encapsulation;

public class Employee {
//	public String name;
//	public int age;
//	public String city;
//	public char gender;
	
	//now create the variables with private keyword.
	   private String name;
	   private int age;
	   private String city;
	   private char gender;
	   
	   //2.Constructor:
	  
	   
//	   public Employee(String name, int age, String city, char gender) {
//			super();
//			this.name = name;
//			this.age = age;
//			this.city = city;
//			this.gender = gender;
//		}
	   
	   public void setName(String name) {  //Methods lo "this" use cheyavachhu.
		   this.name = name;
		  
	   }
	   
	   public void setAge(int age) {
		   if(age>20) {
			   this.age = age;
		   }
		   else {
			   System.out.println("Cant access");
		   }
	   }
   
	   public String getName() {
		   return name;
	   }
	  
	public int getAge() {
		   return age;
	   }
	   
	   
	   
     public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public char getGender() {
		return gender;
	}

	public void setGender(char gender) {
		this.gender = gender;
	}

	public static void main(String[] args) {
		//Employee e = new Employee();
//		e.name ="vereesh";
//		e.age = 25;
//      	e.city = "gty";
//     	e.gender= 'm';
     //System.out.println(e.name+":" +e.age+ ":" +e.city+ ":" +e.gender);
     
	//e.setName("praveen");
	//e.setAge(25);
	//System.out.println(e.getName()+":" +e.getAge());

	}

}
