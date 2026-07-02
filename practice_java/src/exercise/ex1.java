package exercise;
class animal{
	String name;
	int age;
	void makesound() {
		System.out.println("animal can make sound");
	}
}
class dog extends animal{
	String breed;
	@Override
	void makesound() {
		System.out.println("dog barks");
	}
	void fetch() {
		System.out.println("dog is fetching");
	}
}
class cat extends animal{
	String color;
	@Override
	void makesound() {
		System.out.println("cat meow");
	}
	void climb(){
		System.out.println("cat is climb");
	}
}
public class ex1 {
	public static void main(String[] args) {
		dog a1=new dog(); 
		a1.makesound();
		a1.name="zuzu";
		a1.age=5;
		a1.fetch();
		System.out.println(a1.name);
		cat c=new cat();
		c.color="white";
		c.makesound();
		c.climb();
		System.out.println(c.color);
	}
}
