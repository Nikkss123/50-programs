package CHAPTER1;
import java.util.*;
public class trapeziumperimeter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter first base: ");
	        double base1 = sc.nextDouble();

	        System.out.print("Enter second base: ");
	        double base2 = sc.nextDouble();

	        System.out.print("Enter first side: ");
	        double side1 = sc.nextDouble();

	        System.out.print("Enter second side: ");
	        double side2 = sc.nextDouble();

	        double perimeter = base1 + base2 + side1 + side2;
	        System.out.printf("Perimeter of Trapezium: %.2f\n", perimeter);

	        sc.close();
	    }
	

	}


