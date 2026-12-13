package in.thiru.arrays;

public class Example32 {

	public static void main(String[] args) {

		int[] numbers = { 5, 1, 4, 7, 10, 0 };

		int max = numbers[0];
		int min = numbers[0];
		for (int number : numbers) {

			if (max < number) {
				max = number;
			}

		}

		for (int number : numbers) {

			if (min > number) {
				min = number;
			}

		}
		
		System.out.println(min);
		System.out.println(max);

	}

}
