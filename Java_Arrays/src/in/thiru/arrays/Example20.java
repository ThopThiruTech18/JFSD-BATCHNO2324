package in.thiru.arrays;

import java.util.Arrays;

public class Example20 {

//	8] WAJP to print the numbers in ascending order without using predefined method.
//	[10,20,50,30,60,40]  -> 10,20,30,40,50,60
//	   1) By using the  predefined method
	public static void main(String[] args) {

		
		//less values keep into leftside greater values we need to keep at right side
		//10,20,30,40,50,60
		
		//Initiolization of the array
		int[] array = { 60, 40, 10, 20, 50, 30 };
		    //           0   1   2   3   4   5

		for (int i = 0; i < array.length; i++) {

			for (int j = 0; j < array.length; j++) {

				if (array[i] > array[j]) {  //10<40
					int temp = array[i];
					array[i] = array[j];
					array[j] = temp;

				}

			}

		}
		
		
		for (int i : array) {
			
			System.out.println(i);
			
		}
		

	}

}
