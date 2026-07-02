package practice_java;

class laptop{
	String name="dell";
}

class bike{
	int price=100;
}

public class mainclass {

	public static void main(String[] args) {
		laptop l1 =new laptop();
		bike b1=new bike();
		System.out.println(l1.name);
		System.out.println(b1.price);
	}

}
