package OOPS_Encapsulation;

public class Department {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		//e.age, e.name & e.city=> are the private members in the Employee class.
		// We can't access the private members outside of the class
		
		//Solution:1. We can create public methods inside the Employee class(Getter and setter methods):
		        //  2. Create constructor:
         e1.setName("vereesh");
         e1.setAge(25);
         e1.setCity("gty");
         e1.setGender('m');
         
         
         e1.setName("praveen"); // we can easy;u update the values using setters methods.
         
		       //Then why setters instead of constructor?
		       // because we need to update the value, we again create the  different object:
		       //Employee e2 = new Employee("shankar", 50, "gtl", 'm'); --> it is unnecessary creating the object again.
         
           // Note: Setters are actually used for updating the values:
            //	  Constructors are actually used for assigning the values initially:
         System.out.println(e1.getName());
         System.out.println(e1.getAge());
         System.out.println(e1.getCity());
         System.out.println(e1.getGender());
	}

}
