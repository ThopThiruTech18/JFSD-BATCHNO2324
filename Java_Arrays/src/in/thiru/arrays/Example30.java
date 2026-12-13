package in.thiru.arrays;

import java.util.Arrays;

public class Example30 {

	public static void main(String[] args) {

//		17 WAJP to find common elements between two arrays. 
//		array1-> [1,2,3,4] array2->[3,4,5,6]  --> 3,4

		int[] bucket1 = { 1, 2, 3, 4 };
		int[] bucket2 = { 3, 4, 5, 6 };

		for (int b1 : bucket1) {

			for (int b2 : bucket2) {

				if (b1 == b2) {
					System.out.println(b1);
				}

			}

		}
	}

}
