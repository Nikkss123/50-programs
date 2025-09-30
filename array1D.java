package CHAPTER1;
import java.util.*;
public class array1D {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner scanner = new Scanner(System.in);

	        // 1D Array
	        System.out.println("Enter the size of the 1D array:");
	        int n = scanner.nextInt();
	        int[] oneDArray = new int[n];
	        System.out.println("Enter elements for the 1D array:");
	        for (int i = 0; i < n; i++) {
	        oneDArray[i] = scanner.nextInt();
	        }
	        System.out.println("1D Array:");
	        for (int i : oneDArray) {
	        System.out.print(i + " ");
	        }
	        System.out.println("\n");

	        //2d array
	        System.out.println("Enter the number of rows and columns for the 2D array:");
	        int rows = scanner.nextInt();
	        int cols = scanner.nextInt();
	        int[][] twoDArray = new int[rows][cols];
	        System.out.println("Enter elements for the 2D array:");
	        for (int i = 0; i < rows; i++) {
	        for (int j = 0; j < cols; j++) {
	        twoDArray[i][j] = scanner.nextInt();
	            }
	        }
	        System.out.println("2D Array:");
	        for (int i = 0; i < rows; i++) {
	        for (int j = 0; j < cols; j++) {
	        System.out.print(twoDArray[i][j] + " ");
	            }
	        System.out.println();
	        }
	        System.out.println();

	        // 3D Array
	        System.out.println("Enter the dimensions (x, y, z) for the 3D array:");
	        int x = scanner.nextInt();
	        int y = scanner.nextInt();
	        int z = scanner.nextInt();
	        int[][][] threeDArray = new int[x][y][z];
	        System.out.println("Enter elements for the 3D array:");
	        for (int i = 0; i < x; i++) {
	        for (int j = 0; j < y; j++) {
	        for (int k = 0; k < z; k++) {
	        threeDArray[i][j][k] = scanner.nextInt();
	                }
	            }
	        }
	        System.out.println("3D Array:");
	        for (int i = 0; i < x; i++) {
	        for (int j = 0; j < y; j++) {
	        for (int k = 0; k < z; k++) {
	        System.out.print(threeDArray[i][j][k] + " ");
	                }
	        System.out.println();
	            }
	        System.out.println();
	        }

	        scanner.close();
	    }
	

	
}
