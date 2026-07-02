package practice_java;
class parant{
	int age=18;                            //field (5)
	parant(String name){                   // in constructor, that parameter called here (2)
		System.out.println(name);         
	}
	void need() {                          //function (3)
		System.out.println("power");
	}
}
class child extends parant{
	child() {
		super("father");                      //in constructor, super keyword declared with parameter (1)
		super.need();                      // super key can call functions (4)
		System.out.println("elder son");
		System.out.println(super.age);      // can access in class fields  (6)
	}
} 

public class superkey {
	public static void main(String[] args) {
		child c1=new child();
	}
}