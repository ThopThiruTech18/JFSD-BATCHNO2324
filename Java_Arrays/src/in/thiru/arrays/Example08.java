package in.thiru.arrays;

public class Example08 {

	// Get the maximum element/value from the array
	public static void main(String[] args) {

//	Index:   0    1    2    3    4    5
//	       +----+----+----+----+----+----+
//	Value: | 12 | 20 | 15 | 60 | 11 |  2 |
//	       +----+----+----+----+----+----+

		int[] numbers = { 12, 20, 15, 60, 11, 2 };

		int maxValue = numbers[0]; //12,20

		for (int number : numbers) {

			if (maxValue > number) {   //12 < 12  X,  12 < 20,20 < 15,20 < 60,60 < 11 X,60 < 2 X
				maxValue = number;
			}

		}
		
		System.out.println(maxValue);

	}

}
