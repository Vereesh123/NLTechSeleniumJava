package stringConcepts;

import java.util.Arrays;

public class StringMethodsConcepts {

	public static void main(String[] args) {
		String s = "Hi This is my Java code and I am so Happy";
		System.out.println(s);
		// 1.Method coming from the String class: length();
		System.out.println(s.length()); //41 characters[including space also] (0-40)
		// 2.Get some character at the particular index.
		System.out.println(s.charAt(0));
		System.out.println(s.charAt(10));
		System.out.println(s.charAt(40));
		//System.out.println(s.charAt(41)); //String Index out of Bound Exception.
		
		 System.out.println(s.indexOf('i'));
		 System.out.println(s.indexOf("i", 2));
		 System.out.println(s.indexOf('i', s.indexOf('i')+1)); //removed the hotcode things.
		 
		 
		 System.out.println(s.indexOf("Java"));
		 System.out.println(s.indexOf("Python")); //giving the negative numbers;
		 
		System.out.println("*****************************");
		
		String mg = "I love java Programming";
		if(mg.toUpperCase().contains("JAVA")) {
			System.out.println("Yes I have");
		}
		else {
			System.out.println("NO");
			
		}
		//Trim method:
		String st = "    Hello Java    ";  //Trimming before and after the words:
		System.out.println(st.trim()); //No how to remove the space between the words:
		
		//Replace method:
		st=st.replace(" ","");
		System.out.println(st);
		
		String su = "Hello Java Nice Meeting you Java";
		su = su.replaceAll("Java", "Python");
		System.out.println(su);
		
		//Starts with and ends with:
		
		String pop = "I Love java programming";
		System.out.println(pop.startsWith("I"));
		System.out.println(pop.startsWith("Love"));
		System.out.println(pop.endsWith("programming"));
		System.out.println();
		
		String names = "Vereesh Akhila";
		System.out.println(names.length());
		System.out.println(names.charAt(0));
		names=names.replace(" ", "");
		System.out.println(names);
		System.out.println(names.startsWith("Vereesh"));
		System.out.println(names.endsWith("Akhila"));
		names=names.replaceAll("Vereesh", "AKhila");
		System.out.println(names);
		
	String vs = new String("SeleniumWebdriver");
	System.out.println(vs);
	String v= "SeleniumWebdriver";
	System.out.println(v);
	System.out.println(v.length());
		System.out.println(v.charAt(16));
		
		//split methods:
		String languages= "Java_Pyton_Ruby_C";
		String lan[]= languages.split("_");
		System.out.println(Arrays.toString(lan));
		
		String programLangguaes= "Java&Pyhton&Ruby&C";
		String lann[]= programLangguaes.split("&");
		System.out.println(Arrays.toString(lann));
		
		String programLan = "Java|Python|Ruby|C";
		//String progranl[]= programLan.split("|");
		//System.out.println(Arrays.toString(progranl)); "|" is not concider a special symbol so
		// we need to write in this way:
		String programL[]= programLan.split("\\|");
		System.out.println(Arrays.toString(programL));
		
		String languageNames = "Java.Pyhton.Ruby.C";
		String lang[]= languageNames.split("\\.");
		System.out.println(Arrays.toString(lang));
		
		//SubString methods:
		
		String latest = "Your order ID is 3748";
		System.out.println(latest.substring(2));
		System.out.println(latest.substring(0, 10));
		System.out.println(latest.substring(10));
				
		

	}

}
