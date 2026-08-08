package arraysprgs;

import java.util.Scanner;

		public class McrossNarray {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        // Step 1: Ask how many rows
		        System.out.print("Enter number of rows: ");
		        int m = sc.nextInt();

		        // Create array with m rows, but columns unspecified yet
		        int[][] jagged = new int[m][];

		        // Step 2: For each row, ask number of columns and fill values
		        for (int i = 0; i < m; i++) {
		            System.out.print("Enter number of columns for row " + i + ": ");
		            int n = sc.nextInt();

		            jagged[i] = new int[n]; // allocate memory for this row

		            // Take input for each element in this row
		            for (int j = 0; j < n; j++) {
		                System.out.print("Enter value for jagged[" + i + "][" + j + "]: ");
		                jagged[i][j] = sc.nextInt();
		            }
		        }

		        // Step 3: Print the jagged array
		        System.out.println("Your jagged array:");
		        for (int i = 0; i < jagged.length; i++) {
		            for (int j = 0; j < jagged[i].length; j++) {
		                System.out.print(jagged[i][j] + " ");
		            }
		            System.out.println();
		        }
		        
		        sc.close();
		    }
		}



