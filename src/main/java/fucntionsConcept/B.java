package fucntionsConcept;

public class B {

	public static void main(String[] args) {
		//System.out.println("B class main method");
		     char ch = 'I';
		     String alpha = String.valueOf(ch);
		
				switch (alpha.toLowerCase()) {
				case "a":
					System.out.println("The character is vowel!" +ch);
					break;
				case "e":
					System.out.println("The character is vowel!!" +ch);
					break;
				case "i":
					System.out.println("The character is vowel!!" +ch);
					break;
				case "o":
					System.out.println("The character is vowel!!" +ch);
					break;
				case "u":
					System.out.println("The character is vowel!!" +ch);
					break;

				default:
					System.out.println("The character is consonant!!!" +ch);
					break;
				}
		

	}

}
