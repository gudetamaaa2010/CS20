 /*
Program: Even And Odds         Last Date of this Revision: December 11, 2026

Purpose: Create an EvenAndOdd application that generates 25 random integers between 0-99 and then displays all the even on one line and all the odds onto the next line.
*/
    //
	package Mastery;

     public class EvensAndOdds 
    
     {

	 public static void main(String[] args) 
	{
		//an array that stores 25 numbers
		 int[] numbers = new int[25];

		// Generate 25 random numbers between 0 and 99
		 for (int i = 0; i < numbers.length; i++) 
	{
		 numbers[i] = (int)(Math.random() * 100);
	}

		// Print all even numbers on the first line
		 System.out.print("Evens: ");
		 for (int i = 0; i < numbers.length; i++) 
	{
		 if (numbers[i] % 2 == 0) {
		 System.out.print(numbers[i] + " ");
	}
	}

	   // displaying content on next line
		 System.out.println();

	   // Print all odd numbers on the second line
		 System.out.print("Odds: ");
		 for (int i = 0; i < numbers.length; i++) 
	{
		 if (numbers[i] % 2 != 0) {
		 System.out.print(numbers[i] + " ");
	}
	}
	
	}
	}

 /* screen dump
      
Evens: 64 24 78 76 50 20 70 22 88 94 68 46 62 26 
Odds: 35 25 77 41 63 95 61 65 25 39 39 

Evens: 48 90 88 92 26 46 6 56 98 52 84 90 30 
Odds: 43 21 93 71 77 43 63 65 45 13 33 49 

Evens: 44 20 28 22 10 46 74 62 58 94 68 42 
Odds: 1 83 7 29 33 73 15 25 7 69 11 11 87 
 */
     

