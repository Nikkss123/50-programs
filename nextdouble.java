package CHAPTER1;
import java.util.*;
public class nextdouble {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter side of the equilateral triangle: ");
	        double side = sc.nextDouble();

	        double area = (Math.sqrt(3) / 4) * side * side;
	        System.out.printf("Area of Equilateral Triangle: %.2f\n", area);

	        sc.close();
	    }
	}
	


