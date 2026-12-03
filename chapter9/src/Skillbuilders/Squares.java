package Skillbuilders;

public class Squares {

	public static void main(String[] args) {
	
		
		//  Declare and initialize an integer array of 5 elements
		  int[] squares = new int[5];

		// Populate the array with the square of each element's index
		  for (int i = 0; i < squares.length; i++) {
		  squares[i] = i * i;
		 }

		 // Display the value of each element in the array
		   for (int i = 0; i < squares.length; i++) {
		   System.out.println("Index " + i + ": " + squares[i]);
		        }
		    }

	}


