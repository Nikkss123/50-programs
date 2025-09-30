package CHAPTER1;

public class evenodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   int[] numbers = {10, 15, 20, 25, 30, 35, 40};

	        System.out.println("Even Numbers:");
	        for (int num : numbers) {
	            if (num % 2 == 0) {
	                System.out.print(num + " ");
	            }
	        }

	        System.out.println("\nOdd Numbers:");
	        for (int num : numbers) {
	            if (num % 2 != 0) {
	                System.out.print(num + " ");
	            }
	        }
	    }

	}

