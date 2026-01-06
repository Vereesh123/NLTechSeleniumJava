package exceptionHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Browser {

	
	public static void main(String[] args) throws InterruptedException {
		System.out.println("Launch the Browser");
		
//		try {
//			Thread.sleep(5000); //delay the script by 5 sec.
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}  
		          
		//Please wait for 5 seconds before executing. ; InterruptedExcepton->coming from compileTimeExceptin.
		 //or using "Throws": 
		Thread.sleep(3000); // But the exception not really handled by using "throws" keyword.
		System.out.println("The browser is launched");
	}
	
	
	//CompileTime exceptions are also called as "Checked Exceptions":
	//It will handled either by using try& catch block or using throws keyword.
	//But using "throws" we can't handle the exceptions really.
	//Using throws: Only throws exception from one place to another place.

	
	//2nd Example:
	public Browser(String excelPath) {
//	 File src =  new File(excelPath);
//	 FileInputStream fis = new  FileInputStream(src); //asking "Throws" or Handle it.Just throw it.
//	   //FileNotFoundException. 
		
	//	"or Handle it"
		
		File src = new File(excelPath);
		try {
			FileInputStream fis = new FileInputStream(src);
		} catch (FileNotFoundException e) {
			
			e.printStackTrace();
		}
		System.out.println("Conitinue the code!!"); // Now it is handled properly by using try & catch block.
		
	 
	}
}
