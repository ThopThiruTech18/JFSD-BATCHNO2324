package in.thiru.arrays;

import java.util.Arrays;

public class Example35 {
	
//			Input: arr[] = [1, 2, 0, 4, 3, 0, 5, 0]
//			Output: [1, 2, 4, 3, 5, 0, 0, 0]
//			Explanation: There are three 0s that are moved to the end.
//
//			Input: arr[] = [10, 20, 30]
//			Output: [10, 20, 30]
//			Explanation: No change in array as there are no 0s.
//
//			Input: arr[] = [0, 0]
//			Output: [0, 0]

	public static void main(String[] args) {

		int[] numbers = {1, 2, 0, 4, 3, 0, 5, 0};  //Output: [1, 2, 4, 3, 5, 0, 0, 0]
		            //i //0  1  2  3  4  5  6  7           j  0  1  2  3  4  5  6  7
		
		//1,2,4,3,5
		
		int[] temp=new int[numbers.length];
		
		
		int j=0;
		for (int i = 0; i <= numbers.length-1; i++) {
			
		     if(numbers[i] != 0)
		     {
		    	 temp[j++]=numbers[i];
		     }
			
		}
		
		while(j < numbers.length)
		{
			temp[j++]=0;
		}

		
		
		System.out.println(Arrays.toString(temp));
		

	}

}
