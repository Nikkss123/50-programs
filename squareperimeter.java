package CHAPTER1;
import java.util.*;
public class squareperimeter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter side of the square: ");
	        double side = sc.nextDouble();

	        double perimeter = 4 * side;
	        System.out.printf("Perimeter of Square: %.2f\n", perimeter);

	        sc.close();
	    }
	
	}


