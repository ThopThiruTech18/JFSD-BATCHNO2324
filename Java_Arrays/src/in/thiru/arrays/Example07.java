package in.thiru.arrays;

public class Example07 {

	public static void main(String[] args) {

		// multiplication of the array
		int[] numbers = { 10, 20, 30, 40 };
		                  //10*1=10x20=200x30=6000x40=240000
		
		int sum = 1;
		for (int number : numbers) {

			sum = sum * number;  //sum -> 1*10=10, 10*20=200, 200*30=6000,  6000*40=2,40,000
		}
		
		System.out.println(sum);



	}

}
