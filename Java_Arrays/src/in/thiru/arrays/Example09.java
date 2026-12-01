package in.thiru.arrays;

public class Example09 {

	// Get the min element/value from the array
	public static void main(String[] args) {

//	Index:   0    1    2    3    4    5
//	       +----+----+----+----+----+----+
//	Value: | 12 | 20 | 15 | 60 | 11 |  2 |
//	       +----+----+----+----+----+----+

		int[] numbers = { 12, 20, 15, 60, 11, 2 };
		
		int minValue=numbers[1];
		
		for(int number:numbers)
		{
			if(minValue > number)
			{
				minValue = number;
			}
		}
		
		System.out.println(minValue);
		
		

		

	}

}
