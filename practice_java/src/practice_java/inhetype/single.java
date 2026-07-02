package practice_java.inhetype;

class animal{
	void eat(){
		System.out.println("animal ccan eat ");
	}
}
class dog extends animal{
	void bark() {
		System.out.println("dog can bark");
	}
}
public class single{

	public static void main(String[] args) {
		dog ob1= new dog(); 
		ob1.eat();
		ob1.bark();
	}

} //it contain one superclass and one sub classes with relation to superclass

