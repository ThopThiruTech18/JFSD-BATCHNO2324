package in.thiru.arrays;

public class Example27 {

	public static void main(String[] args) {

		int[] a = { 1,2,3,4,5,8,10,30};  //1,3,5    2,4,8,10,30
		
		
		int evenCount=0;
		int oddCount=0;
		
		for (int i : a) {  //1,2,3,4,5,8,10,30
			
			if(i %2==0) //1==0,0==0
			{
				evenCount++; //5
			}
			else
			{
				oddCount++; //3
			}
			
		}
		
		System.out.println("evenCount "+evenCount);
		System.out.println("oddCount "+oddCount);


	}

}
