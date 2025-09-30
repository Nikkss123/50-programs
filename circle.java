package CHAPTER1;
import java.util.*;
public class circle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter radius of the circle: ");
	        double radius = sc.nextDouble();

	        double perimeter = 2 * Math.PI * radius;
	        System.out.printf("Perimeter of Circle: %.2f\n", perimeter);

	        sc.close();
	    }
	
	

}
