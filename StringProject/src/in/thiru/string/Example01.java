package in.thiru.string;

public class Example01 {
	
	public static void main(String[] args) {
		
		
//		1)LITERAL APPROCH
//	--------------
		String name="Thirumalesh@6543";
		String shortName="Thiru";
		String numbers="9078665";
		String spclChars="!@#$%^&*()";
		
//		2)NEW KEYWORD 
//		--------------
		String name1=new String("Thirumalesh@6543");
		String name2=new String("Thiru");
		String name3=new String("9078665");
		String name4=new String("!@#$%^&*()");
		
//		3)Character Arrays 
//		------------------
		char[] chrs={'t','h','i','r','u'};
		String name5=new String(chrs);
		System.out.println(name5);
		
	}

}
