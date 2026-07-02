package practice_java;

class cls1{
	static String name="karthi";
	static void display() {
		System.out.println("sri karthi");
	}
}
public class static_keyword {
	static int mark=100;
	static{
		System.out.println("hiii");
	}
	public static void main(String[] args) {
		cls1 c1=new cls1();
		cls1.name="raj";
		System.out.println(cls1.name);
		cls1.display();
		System.out.println(mark);
		static_keyword sk=new static_keyword();
	}
}
