package in.thiru.arrays;

public class Example33 {

	public static void main(String[] args) {

		int[] numbers = { 5, 1, 4, 7, 10, 0 ,10};

		int firstMax = numbers[0];
		int secondMax = numbers[0];

		for (int number : numbers) {

			if (firstMax < number) {

				secondMax = firstMax;
				firstMax = number;
			}
			else if( secondMax < number && firstMax !=number )
			{
				secondMax = number;
			}

		}
		
		System.out.println(firstMax);
		System.out.println(secondMax);
		

	}

}
