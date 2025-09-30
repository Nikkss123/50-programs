package CHAPTER1;
import java.util.*;
public class areaisosceles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner sc = new Scanner(System.in);

	        System.out.print("Enter base of the isosceles triangle: ");
	        double base = sc.nextDouble();

	        System.out.print("Enter height of the isosceles triangle: ");
	        double height = sc.nextDouble();

	        double area = 0.5 * base * height;
	        System.out.printf("Area of Isosceles Triangle: %.2f\n", area);

	        sc.close();
	}

}
