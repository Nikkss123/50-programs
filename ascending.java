package CHAPTER1;

public class ascending {

	public static void main(String[] args) {
		

        int start = 1;
        int end = 10;  

       
        System.out.println("Ascending Order:");
        for (int i = start; i <= end; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); 

        
        System.out.println("\nDescending Order:");
        for (int i = end; i >= start; i--) {
            System.out.print(i + " ");
        }
        System.out.println(); 
    }
	}


