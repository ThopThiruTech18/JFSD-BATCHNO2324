package in.thiru.arrays;

import java.util.Arrays;

public class Example06 {

	public static void main(String[] args) {

		// sum of the array elements/values
		int[] numbers = { 10, 20, 30, 40 };

		int sum = 0;
		for (int number : numbers) {

			sum = sum + number;  //sum -> 0+10=10, 10+20=30, 30+30=60,  60+40=100
		}
		
		System.out.println(sum);

	}

}
