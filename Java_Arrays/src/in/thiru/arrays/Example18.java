package in.thiru.arrays;

public class Example18 {

//	5] WAJP to print only first duplicate value in the array.[5,1,4,7,10,1,4] //start to end <  ----> , ++
//                                                    0 1 2 3 4  5 6  //end to start >  <---- , --
	// i
	public static void main(String[] args) {

		int[] array = { 5,1,4,7,10,1,4};  //7,10

		for (int i = 0; i < array.length; i++) {

			boolean isUnique = true;
			for (int j = 0; j < array.length; j++) {

				if (i != j && array[i] == array[j]) {
					isUnique = false;
				}

			}

			if (isUnique == false) {
				System.out.println(array[i]);
				break;
				
			}

		}

	}

}
