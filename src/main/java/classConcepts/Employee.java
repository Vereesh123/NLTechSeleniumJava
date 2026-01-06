package classConcepts;

public class Employee {
	
	String name;     // Non static- Instance variable:
	String disignation; // Non static - Instance variable:
	String department;
	int salary;
	boolean isPermanent;

	public static void main(String[] args) {
		// 1. Reference object:
		Employee emp = new Employee();
		Employee emp1 = new Employee();  // emp1=< reference variable=> stored in stack memory
		
		new Employee(); // No Reference object:=> Yes we created one more object:-stored in heap also:
		emp.name="Vereesh";
		emp.disignation= "Identity engineer";
		emp.department = "IT";
		emp.salary = 72;
		emp.isPermanent = true;
		
		emp1.name="Akhila";      //new Employee()=> is an object-> stored in heap memory; 
		emp1.disignation= "Identity engineer";
		emp1.department = "IT";
		emp1.salary = 82;
		emp1.isPermanent = true;
		
		emp.salary = 92;
		emp1.salary = 937;
		System.out.println("Name:" +emp.name+",Designation:" +emp.disignation+",DEPARTMENT:" +emp.department+",SALARY:" +emp.salary+",PERMANENT:" +emp.isPermanent);
		System.out.println("Name:" +emp1.name+",Designation:" +emp1.disignation+",DEPARTMENT:" +emp1.department+",SALARY:" +emp1.salary+",PERMANENT:" +emp1.isPermanent);
		 System.out.println();
		 
		System.out.println(new Employee().name="Amrutha");
		System.out.println(new Employee().disignation ="Identity engineer");
		System.out.println(new Employee().department= "IT");
		System.out.println(new Employee().salary=22);
		System.out.println(new Employee().isPermanent= true);
		System.out.println();
		
		//3rd Type: Null reference object:
		Employee emp2 = new Employee();
		//emp2 = null;  // So we already initialize the value is NULL through reference: 
		emp2.name = "Anil";  //We can do nothing on this:
		emp2.department = "IT";
		emp2.isPermanent = true;
		System.out.println(emp2.name);
		System.out.println(emp2.department);
		System.out.println(emp2.isPermanent);
		 /// so that again we can create the object with same reference:
		  emp2 = new Employee();
		  emp2.name = "Rohit";
		  emp2.department = "IT";
		  emp2.isPermanent = true;
		  System.out.println(emp2.name);
		  System.out.println(emp2.department);
		  System.out.println(emp.isPermanent);
		  
		  //Garbage collector: Clean the garbage files stored in the memory
		  System.gc();
		
		
	}

}
