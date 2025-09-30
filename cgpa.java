package CHAPTER1;
import java.util.*;
public class cgpa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number of subjects: ");
	        int n = sc.nextInt();

	        double[] grades = new double[n];
	        double total = 0;

	        
	        for (int i = 0; i < n; i++) {
	            System.out.print("Enter grade point for subject " + (i + 1) + ": ");
	            grades[i] = sc.nextDouble();
	            total += grades[i];
	        }

	        
	        double cgpa = total / n;
	        System.out.printf("Your CGPA is: %.2f\n", cgpa);

	        sc.close();
	    }
	}
	


