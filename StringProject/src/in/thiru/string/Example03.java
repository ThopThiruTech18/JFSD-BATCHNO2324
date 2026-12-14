package in.thiru.string;

public class Example03 {
	
	public static void main(String[] args) {
		
		
//		1)HOW TO ACCESS THE CHARACTER
//	--------------
		String name="Thiru";
		         //  012345    
		
		System.out.println(name.charAt(0));//T
		System.out.println(name.charAt(1));//h
		System.out.println(name.charAt(2));//i
		System.out.println(name.charAt(3));//r
		System.out.println(name.charAt(4));//u
//		System.out.println(name.charAt(5));
		
		
		char[] ch = name.toCharArray(); // ['T','h','i','r','u']
										//   0   1   2   3   4

		System.out.println(ch[0]); //T
		System.out.println(ch[1]); //h
		System.out.println(ch[2]); //i
		System.out.println(ch[3]); //r
		System.out.println(ch[4]); //u
	
		
		
		
		
	}

}
