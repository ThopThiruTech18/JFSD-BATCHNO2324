package in.thiru.arrays;

import java.util.Arrays;

public class Example37 {

//	Input: arr[] = {1, 0, 20, 4, 3, 0, 0, 5}
//	Output: 0 0 0 1 20 4 3 5
//
//
//	Input: arr[] = {1, 0, 2, 0, 3, 0}
//	Output: 0 0 0 1 2 3

	public static void main(String[] args) {

		int[] nums = { 1, 0, 20, 4, 3, 0, 0, 5 }; //lenght=8
		             //0  1   2  3  4  5  6  7

		int[] temp = new int[nums.length];
		
		//{ 0, 0, 0, 0, 0, 0, 0, 0 }
		//  0  1  2  3  4  5  6  7
		
		int j=nums.length-1;//8-1=7
		
		for (int i = nums.length-1; i >= 0; i--) {
			
			if(nums[i] != 0)
			{
				temp[j--]=nums[i];
			}
			
		}

	}

}
