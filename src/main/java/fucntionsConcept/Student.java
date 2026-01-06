package fucntionsConcept;

import java.util.Arrays;

public class Student {
	
	      //RealTime Requirements:
	       //1. Write a function we have to fetch students marks based on their names?
	
	
	           
	     int total = -1;
	   public int getStudentMarks(String name) {
		   System.out.println("Student name is:" +name);
		   if(name.equals("vereesh")) {
			   int score=95;
			   int negativeMarks= -5;
		   total = score+negativeMarks;
		   //return totalScore;
		   }
		   else if (name.equals("mahesh")) {
			   int score=90;
			   int negativeMarks= -3;
			    total = score+negativeMarks;
//			   //return totalScore;
		   }
		   else if (name.equals("nishanth")) {
			   int score=90;
			   int negativeMarks= -4;
			   total = score+negativeMarks;
			   //return totalScore;
		   }
		   else if (name.equals("akhila")) {
			   int score=90;
			   int negativeMarks= -7;
			   total = score+negativeMarks;
			 //  return totalScore;
		   }
		   else {
			   System.out.println("Student name is Incorrect:" +name);
		   }
		return total;
		   
	   }
	       public static void main(String[] args) {
		     
	    	  Student stu = new Student();
	    	int marks=  stu.getStudentMarks("nishanth");
	    	System.out.println("Total Marks:" +marks);
	    	if(marks>0) {
	    		System.out.println("Print the marks sheet");
	    	}
	    	else {
    		System.out.println("Dont print the marks sheet");
	    	}

	    	  

	}

}
