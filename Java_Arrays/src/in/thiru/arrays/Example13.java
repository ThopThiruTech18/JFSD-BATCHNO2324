package in.thiru.arrays;

public class Example13 {

//	5] WAJP to print only unique values in the array.[5,1,4,7,10,1,4] //start to end <  ----> , ++
//                                                    0 1 2 3 4  5 6  //end to start >  ----> , --
	// i
	public static void main(String[] args) {

		int[] array = { 5, 1, 4, 7, 10, 1, 4 };

		
		System.out.println("Forword Direction");
		for (int i = 0; i <=6 ; i++) {

			System.out.println(array[i]);

		}
		
		
		System.out.println("Backword Direction");
		for (int i = 6; i >= 0; i--) {
			System.out.println(array[i]);
			
		}
		
		
		
		

	}

}
