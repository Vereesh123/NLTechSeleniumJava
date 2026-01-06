package accessModifer2;

import accessModifier.Car;

public class Honda extends Car { //SubClass // Access another package class from another import that package.

	public static void main(String[] args) {
		Honda h = new Honda();
		h.name = "Honda";
		h.model = "B1";
		//h.lice
		//h.pri
		
		System.out.println(h.name+": " +h.model);

	}

}
