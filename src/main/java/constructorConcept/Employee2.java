package constructorConcept;

public class Employee2 {
//1. employee can register themselves with name and age given
//2. name, age & salary
//3. name, age, salary, dob, isActive and gender
//4. name, age and dob
//5. System should not allow any employee with Bank data. imp.
	
	
	String name;  //these are the class variables defined are the global level which are in non static in nature, stored in the heap memory:
	int age;
	double salary;
	boolean isActive;
	char gender;
	
	
	public Employee2(String name, int age) {    //3 type unnai. Assign only local value, both global and local, same variables.
		System.out.println("Name is:" +name+ " Age is:" +age);  //printing the values:
//		name = empName; // Assign your local variable to global variable value.
//		age = empAge;
				this.name = name; // this.global variable= local variable
				this.age = age; // this.gloabal variable = local variable:
				
				//this: with the help  this keyword , you can actually assign your local variable to global variable.
	}

	
	
	public Employee2(String name, int age, double salary, boolean isActive, char gender) {
		
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.isActive = isActive;
		this.gender = gender;
	}



	public static void main(String[] args) {
		Employee2 e1 = new Employee2("vereesh", 25);                    // going to local variable.
		System.out.println("Name is:" +e1.name+ " Age is:" +e1.age);    //Global level variable: result: Null.
		                                                                //How to assign the name and age values? global level
		Employee2 e2 = new Employee2("manish", 26);                                                           //Solution: Assign your local variable value to the global variable value.
		Employee2 e3 = new Employee2("veena", 23, 9993883, false, 'f');                                                            //  Assign your local variable age value to global variable age value.
		System.out.println("Name is:" +e3.name+ " Age is:" +e3.age+ ",SALARY:" +e3.salary);                                                             // changing the local variable values = empName, empAge
		                                                                     //or
	                         //update the values: 4th concept                                          // Can i take the variables gloabal & l; local same? string name, string age
                                                                        //		       name = name;
       e3.name= "veenamahi";                                                      //		       age = age;   Reuslt: how  to know the which name is global, and which name is local?
       System.out.println("Name is:" +e3.name+ " Age is:" +e3.age+ ",SALARY:" +e3.salary);                                                    //Java is also not understand.
                                                                        //                so for that we use "this" keyword.
		
		

	}


	

}
