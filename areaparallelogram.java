package CHAPTER1;
import java.util.*;
public class areaparallelogram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter base of the parallelogram: ");
        double base = sc.nextDouble();

        System.out.print("Enter height of the parallelogram: ");
        double height = sc.nextDouble();

        double area = base * height;
        System.out.printf("Area of Parallelogram: %.2f\n", area);

        sc.close();
    }

	}


