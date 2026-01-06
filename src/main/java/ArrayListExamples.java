import java.util.ArrayList;
import java.util.Arrays;

public class ArrayListExamples {

	public static void main(String[] args) {
		  //WAP Program in Array List class.
		   // No datatypes are used.
		    //These method called as RAW Type:
		    ArrayList ar = new ArrayList();
		    ar.add(10);
		    ar.add(200);
		    ar.add(9999);
		    ar.add(88.35f);
		    ar.add(999999.9);
		    ar.add("Vereesh");
		    ar.add('A');
		    System.out.println(ar.size());
		    System.out.println(ar);
		    System.out.println(ar.get(3));
		    
		    ar.remove(3);
		    System.out.println("After removing index 3, total size is:" +(ar.size()));
		    System.out.println(ar);
		    //System.out.println(ar.get(-1));
		    
		    System.out.println("Using for loop for print ArrayList values!!!:");
		    for(int i=0; i<ar.size(); i++) {
		    	//System.out.println(ar);
		    	System.out.println(ar.get(i));
		    }
		    
		    System.out.println();
		    Object o[]= new Object[5];
		    o[0] = "Vereesh";
		    o[1]= 25;
		    o[2]= "Gooty";
		    o[3]= 'm';
		    o[4]= "Tecnics";
		    
		    System.out.println(Arrays.toString(o));
		    
		    
		    
		    		
		    

	}

}
