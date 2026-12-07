package in.thiru.arrays;

public class Example25 {

	public static void main(String[] args) {

		int[] a = { 10, 30, 15, 36, 10, 30, 30 };

		boolean[] isVisited = new boolean[a.length];// false,false,false,false,true,true,true

		for (int i = 0; i < a.length; i++) {

			if (isVisited[i])
				continue;
		
			int count= 1;

			for (int j = i + 1; j < a.length; j++) {
				
				if(a[i] == a[j])
				{
					count=count+1;
					isVisited[j]=true;
				}

			}
			
			System.out.println(a[i]+"  :  "+count);

		}

	}

}
