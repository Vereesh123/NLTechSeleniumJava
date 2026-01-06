package JavaSessions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class LoopsConcept {

	public static void main(String[] args) {
	   
		     ArrayList ar = new ArrayList();
		     ar.add("Vereesh");
		     ar.add("gates");
		     ar.add("ap model scholl");
		     ar.add("mpup");
		     ar.add("tecnics");
		     ar.add("credenti");
		     ar.add("gooty");
		     ar.add("9701232618");
		     
		     System.out.println("Total length:" +(ar.size()));
		     System.out.println(ar);
		     
		     System.out.println(ar.get(0));
		     System.out.println(ar.get(3));
		     //System.out.println(ar.get(-1));
		    // System.out.println(ar.get(9));
		     
		     for(int i=0; i<ar.size();i++) {
		    	// System.out.println(ar);
		    	 System.out.println(ar.get(i));
		     }
		     
		     System.out.println();
		     
		     ar.remove(7);
		     System.out.println("After removing the index:" +(ar.size()));
		     System.out.println("After removing:" +(ar));
		     
		    ar.remove(0);
		    System.out.println(ar);
		    
		    System.out.println();
		    
		    ArrayList<String>studentList = new ArrayList<String>();
		    studentList.add("Vereesh");
		    studentList.add("praveen");
		    studentList.add("akhila");
		    studentList.add("krishna");
		    studentList.add("shankar");
		    studentList.add("gooty");
		    
		    System.out.print("Total length:" +(studentList.size()));
		    System.out.println(studentList);
		    System.out.println();
		    
		    for(String names:studentList) {
		    	System.out.println(names);
		    	if(names.contains("akhila")) {
		    		System.out.println("Name is found");
		    		break;
		    	}
		    }
		     
		     		
		     
		     
		     
	
		
		
	      
		
	  
	  
		 
	 
	  
	  

	
		
		
		
		
	}

}
