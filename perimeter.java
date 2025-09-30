  

       
package CHAPTER1;
	import java.util.*;
public class perimeter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Enter first side: ");
	        double side1 = sc.nextDouble();

	        System.out.print("Enter second side: ");
	        double side2 = sc.nextDouble();

	        System.out.print("Enter third side: ");
	        double side3 = sc.nextDouble();

	        double perimeter = side1 + side2 + side3;
	        System.out.printf("Perimeter of Scalene Triangle: %.2f\n", perimeter);

	        sc.close();
	    }
	

	}


