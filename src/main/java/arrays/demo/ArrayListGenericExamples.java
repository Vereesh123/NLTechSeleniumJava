package arrays.demo;

import java.util.ArrayList;

public class ArrayListGenericExamples {

	public static void main(String[] args) {
		
		// ArrayList :Generic Methods
		//Int->integer, byte->Byte, short->Short, boolean->Boolean, char->Character, String->String.

		
	         ArrayList<Integer> studentList = new ArrayList<Integer>();
	         studentList.add(99);
	         studentList.add(95);
	         studentList.add(85);
	         studentList.add(76);
	         studentList.add(65);
	         studentList.add(53);
	         studentList.add(35);
	         System.out.println("Total size of an Array:" +(studentList.size()));
	         System.out.println(studentList);
	         
	         //Shrinking or Removing one array element:
	         studentList.remove(6);
	         System.out.println("Total size of an array after removing index 5:" +(studentList.size()));
	         System.out.println(studentList);
	         studentList.remove(5);
	         System.out.println("Total size of an array removing:" +(studentList.size()));
	         System.out.println(studentList);
	         studentList.remove(4);
	         System.out.println("Total size of an array removing:" +(studentList.size()));
	         System.out.println(studentList);
	         
	         studentList.remove(3);
	         System.out.println("Total size of an array removing:" +(studentList.size()));
	         System.out.println(studentList);
	         
	         studentList.add(3,100);
	         System.out.println("Total size of an array adding:" +(studentList.size()));
	         System.out.println(studentList);
	         studentList.add(200);
	         System.out.println("Total size of an array adding:" +(studentList.size()));
	         System.out.println(studentList);
	         
	         System.out.println("++++++++++++++++++++++++++!!!!");
	         
	        ArrayList<String> names_List = new ArrayList<String>();
	        
	        names_List.add("Vereesh");
	        names_List.add("Kumar");
	        names_List.add("Veeru");
	        names_List.add("Akhila");
	        names_List.add("praveen");
	        names_List.add("shankar");
	        
	        System.out.println("Total size of string array:" +(names_List.size()));
	        
	        for(String s:names_List) {
	        	System.out.println(s);
	        	if(s.contains("Vereesh")) {
	        		System.out.println("vereesh name is found");
	        		break;
	        	}
	        }
//	        System.out.println(names_List);
//	        
//	        names_List.remove(2);
//	        System.out.println("Size of string array after removing single index:" +(names_List.size()));
//	        System.out.println(names_List);
//	        names_List.remove(1);
//	        System.out.println("Size of string array after removing single index:" +(names_List.size()));
//	        System.out.println(names_List);
//	        
//	        names_List.add(4, "gates");
//	        names_List.add("tecnics");
//	        System.out.println("Size of string array after adding:" +(names_List.size()));
//	        System.out.println(names_List);
//	        
//	        names_List.add(1, "hyderabad");
//	        System.out.println("Size of string array after adding:" +(names_List.size()));
//	        System.out.println(names_List);
//	        
//	        names_List.set(1, "Bangalore");
//	        System.out.println("Size of string array after adding:" +(names_List.size()));
//	        System.out.println(names_List);
//	        
//	        names_List.removeAll(names_List);
//	        System.out.println("Size of string array after removing all:" +(names_List.size()));
//	        System.out.println(names_List);
	        
	         System.out.println("++++++++++++++++++++++++++++++++++++++++++!!!!");
	         
	         ArrayList<Object> obj = new ArrayList<Object>();
	         obj.add("tecnics Integration technolgies");
	         obj.add(3748);
	         obj.add(72.28f);
	         obj.add("9701232618");
	         obj.add(20/07/2000);
	         System.out.println("Total size of an array:" +(obj.size()));
	        // System.out.println(obj);
	         
	         for(Object o:obj) {
	        	 System.out.println(o);
	        	 
	         }
	         
	         
	         
	         
	        
	         
	     
	}

}
