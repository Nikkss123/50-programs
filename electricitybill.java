package CHAPTER1;
import java.util.*;
public class electricitybill {

	
		// TODO Auto-generated method stub
		 public static void main(String[] args) {
		        Scanner input = new Scanner(System.in);

		        System.out.print("Enter the number of units consumed: ");
		        int units = input.nextInt();

		        double billAmount = 0.0;

		        

		        if (units <= 100) {
		            billAmount = units * 5.0;
		        } else if (units <= 200) {
		            billAmount = (100 * 5.0) + ((units - 100) * 7.0);
		        } else {
		            billAmount = (100 * 5.0) + (100 * 7.0) + ((units - 200) * 10.0);
		        }

		        System.out.println("Units Consumed: " + units);
		        System.out.println("Total Electricity Bill: Rs. " + billAmount);

		        input.close();
		    }
		
	

}
