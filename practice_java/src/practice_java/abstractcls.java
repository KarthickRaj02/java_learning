package practice_java;

abstract class vehicle {
	
	abstract void speed();
	void brand() {
		System.out.println("ktm");
	}
}
class bike1 extends vehicle{
	void speed() {
		System.out.println("100kmp");
	}
}
class car1 extends vehicle{

	@Override
	void speed() {
		System.out.println("150kmp");
	}
	
}

public class abstractcls{
	public static void main(String[] args) {
		bike1 b1=new bike1();
		car1 c1=new car1();
		b1.brand();
		b1.speed();
		c1.brand();
		c1.speed();
	}
}