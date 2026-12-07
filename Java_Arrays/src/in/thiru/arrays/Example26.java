package in.thiru.arrays;

public class Example26 {

	public static void main(String[] args) {

		int[] a = { 36, 15, 30, 10 };

		int num = 10;

		boolean isPresent = false;

		for (int i : a) {

			if (num == i)// 30 == 30
			{
				isPresent = true;
			}

		}
		
		if(isPresent==true)
		{
			System.out.println("Given element is present");
		}
		else
		{
			System.out.println("Given element is not present");
		}

	}

}
