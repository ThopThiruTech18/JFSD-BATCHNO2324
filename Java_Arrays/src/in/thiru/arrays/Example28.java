package in.thiru.arrays;

public class Example28 {

	public static void main(String[] args) {

		int[] numbers = { 1, 2, 3, 4, 5, 8, 10, 30 }; // 1,3,5 2,4,8,10,30

		System.out.println("Even Numbers are :");

		for (int number : numbers) { // 1,2,3,4,5,8,10,30

			if (number % 2 == 0) {
				System.out.print(number + " , ");
			}

		}

		System.out.println();
		System.out.println("Odd Numbers are :");
		for (int number : numbers) {

			if (number % 2 != 0) {
				System.out.print(number + " , ");
			}

		}

	}

}
