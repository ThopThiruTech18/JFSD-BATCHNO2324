package in.thiru.arrays;

public class Example11 {

//	5] WAJP to print only unique values in the array.[5,1,4,7,10,1,4] //start to end <
//                                                    0 1 2 3 4  5 6  //end to start >
	// i
	public static void main(String[] args) {

		int[] array = { 5, 1, 4, 7, 10, 1, 4 };

		for (int i = 0; i <= array.length - 1; i++) {  //0 < 6,1 < 6, 2<=6

			System.out.println(array[i]);

		}

	}

}
