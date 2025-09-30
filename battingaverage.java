package CHAPTER1;
import java.util.*;
public class battingaverage {

 public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.print("Enter the total runs scored: ");
    int totalRuns = input.nextInt();

    System.out.print("Enter the number of times dismissed: ");
    int dismissals = input.nextInt();

   
    if (dismissals == 0) {
        System.out.println("Cannot calculate batting average: Player has not been dismissed.");
    } else {
      
        double battingAverage = (double) totalRuns / dismissals;
        System.out.printf("The batting average is: %.3f%n", battingAverage);
    }

    input.close();
}
}
