package CHAPTER1;
import java.util.*;
public class areareactangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter length of the rectangle: ");
	        double length = sc.nextDouble();

	        System.out.print("Enter width of the rectangle: ");
	        double width = sc.nextDouble();

	        double area = length * width;
	        System.out.printf("Area of Rectangle: %.2f\n", area);

	        sc.close();
	}

}
