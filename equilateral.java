package CHAPTER1;
import java.util.*;
public class equilateral {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter side of the equilateral triangle: ");
        double side = sc.nextDouble();

        double perimeter = 3 * side;
        System.out.printf("Perimeter of Equilateral Triangle: %.2f\n", perimeter);

        sc.close();
    }
}
	


