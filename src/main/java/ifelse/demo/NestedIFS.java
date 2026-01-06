package ifelse.demo;

public class NestedIFS {
     //Nested IFs (If inside If) =>also called as Nested Ifs.
	public static void main(String[] args) {
		float num =89.9f;
		if(num >=90) {
			
			System.out.println("Grade A");
			if(num >=94) {
				
				System.out.println("Grade A++");
				if (num>=95) {
					
				System.out.println("You got 100 % scholarship");
				if(num == 100) {
					System.out.println("You are promoted");
				}
			}
			}
		}
		else {                            // Below 90 mean 89. //lessathan 0r equal to 80.
			System.out.println("You are not eligible for scholarship");
			
			if(num<=80) {
				System.out.println("Grade B");
				
				if(num<=60) {
					System.out.println("Grade C");
					if(num <40) {   //40<40 no it isn equal to.
						System.out.println("You are failed");
					}
				}
			}
			else {
				System.out.println("Since you have got 81 to 89, your are eligible for 50% scholarship");
			}
		}

	}

}
