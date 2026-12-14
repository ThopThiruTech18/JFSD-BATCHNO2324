package in.thiru.string;

public class Example4 {

	public static void main(String[] args) {

//		1)HOW TO ACCESS THE CHARACTER
//	--------------
		String name = "WELCOME TO HYDERABAD";
		// 01234

//		System.out.println(name.charAt(0));//T
//		System.out.println(name.charAt(1));//h
//		System.out.println(name.charAt(2));//i
//		System.out.println(name.charAt(3));//r
//		System.out.println(name.charAt(4));//u
//		System.out.println(name.charAt(5));//T
//		System.out.println(name.charAt(6));//h
//		System.out.println(name.charAt(7));//i
//		System.out.println(name.charAt(8));//r
//		System.out.println(name.charAt(9));//u
//		System.out.println(name.charAt(10));//T
//		System.out.println(name.charAt(11));//h
//		System.out.println(name.charAt(12));//i
//		System.out.println(name.charAt(13));//r
//		System.out.println(name.charAt(14));//u
//		System.out.println(name.charAt(15));//T
//		System.out.println(name.charAt(16));//h
//		System.out.println(name.charAt(17));//i
//		System.out.println(name.charAt(18));//r
//		System.out.println(name.charAt(19));//u

		for (int i = 0; i <= name.length() - 1; i++) { //
			System.out.println(name.charAt(i));

		}

		char[] ch = name.toCharArray(); // ['T','h','i','r','u']
										// 0 1 2 3 4

//		System.out.println(ch[0]); //T
//		System.out.println(ch[1]); //h
//		System.out.println(ch[2]); //i
//		System.out.println(ch[3]); //r
//		System.out.println(ch[4]); //u

		for (int i = 0; i < name.length(); i++) {System.out.println(ch[i]);}

	}

}
