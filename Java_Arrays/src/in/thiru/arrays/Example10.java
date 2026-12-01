package in.thiru.arrays;

public class Example10 {

	// Get the min element/value from the array
	public static void main(String[] args) {

//	Index:   0    1    2    3    4    5
//	       +----+----+----+----+----+----+
//	Value: | 12 | 20 | 15 | 60 | 11 |  2 |
//	       +----+----+----+----+----+----+

		int[] numbers = { 12, 20, 15, 60, 11, 2 };

		int minValue = numbers[0];
		int maxValue = numbers[0];

		for (int number : numbers) {

			if (minValue > number) {
				minValue = number;
			}

		}
		
		for (int number : numbers) {
			
			if(maxValue < number)
			{
				maxValue = number;
			}
			
		}
		
		System.out.println(minValue);
		System.out.println(maxValue);

	}

}
