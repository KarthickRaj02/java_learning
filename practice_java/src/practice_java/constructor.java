package practice_java;

public class constructor {
	
		int num;
		String name;
		
		constructor(){
			System.out.println("hello");
		}
	
	public static void main(String[] args) {
		constructor ob1= new constructor();
		constructor ob2= new constructor();
		System.out.println(ob1.num);
		System.out.println(ob2.name);

	}

}
