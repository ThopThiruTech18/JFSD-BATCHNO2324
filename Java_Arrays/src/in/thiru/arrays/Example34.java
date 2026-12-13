package in.thiru.arrays;

public class Example34 {

	public static void main(String[] args) {

		int[] numbers = { 5, 1, 4, 7, 10,10};

		int firstMin = numbers[0];
		int secondMin = numbers[0];

		for (int number : numbers) {

			if (firstMin > number) {

				secondMin = firstMin;
				firstMin = number;
			}
			else if( secondMin > number && firstMin !=number )
			{
				secondMin = number;
			}

		}
		
		System.out.println(firstMin);
		System.out.println(secondMin);
		

	}

}
