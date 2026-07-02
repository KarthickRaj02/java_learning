package practice_java;

public class parameter_con {
	int number;
	String name;
	
	parameter_con(int a, String b){
		number=a;
		name=b;
	}

	public static void main(String[] args) {
		parameter_con ob1= new parameter_con(16,"karthick");
		parameter_con ob2=new parameter_con(12,"sri");
		System.out.println(ob1.number);
		System.out.println(ob2.name);
	}

}
