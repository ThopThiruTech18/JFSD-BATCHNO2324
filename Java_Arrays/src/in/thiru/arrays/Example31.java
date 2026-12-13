package in.thiru.arrays;

import java.util.Iterator;

public class Example31 {

	public static void main(String[] args) {

		int[] a = { 1, 2, 4, 5 };

		int sum1 = 0;
		
		for (int i : a) {
			sum1=sum1+i;
		}
		System.out.println(sum1);
		
		int sum2=0;
		for (int i = 1; i <=5; i++) {
			
			sum2=sum2+i;
			
		}
		System.out.println(sum2);
		
		System.out.println(sum2-sum1);


	}

}
