 /*
Program: RandomStats         Last Date of this Revision: December 11, 2026

Purpose: Create a RandomStats application that generates 500 random numbers between 0 and 9 and then display the number of occurrences of each number.
*/
    		

		package Mastery;

		public class RandomStats 
	{
				//main method
		public static void main(String[] args) 
	{
	
		        // an array to store the counts for numbers 0 through 9
		        int[] counts = new int[10];

		        // Generate 500 random numbers between 0 and 9
		        for (int i = 0; i < 500; i++) 
	{
		            int randomNum = (int)(Math.random() * 10);
		            counts[randomNum]++;
	}

		        // Display how many times each number occurred
		        for (int i = 0; i < 10; i++) 
	{
		            System.out.println("Number " + i + " occurred " + counts[i] + " times.");
	}
	}

	}

/* screen dump
	      
Number 0 occurred 46 times.
Number 1 occurred 51 times.
Number 2 occurred 49 times.
Number 3 occurred 45 times.
Number 4 occurred 56 times.
Number 5 occurred 45 times.
Number 6 occurred 58 times.
Number 7 occurred 47 times.
Number 8 occurred 48 times.
Number 9 occurred 55 times.

Number 0 occurred 49 times.
Number 1 occurred 52 times.
Number 2 occurred 54 times.
Number 3 occurred 50 times.
Number 4 occurred 47 times.
Number 5 occurred 44 times.
Number 6 occurred 41 times.
Number 7 occurred 63 times.
Number 8 occurred 48 times.
Number 9 occurred 52 times.

Number 0 occurred 35 times.
Number 1 occurred 50 times.
Number 2 occurred 60 times.
Number 3 occurred 33 times.
Number 4 occurred 58 times.
Number 5 occurred 45 times.
Number 6 occurred 46 times.
Number 7 occurred 49 times.
Number 8 occurred 81 times.
Number 9 occurred 43 times.

*/