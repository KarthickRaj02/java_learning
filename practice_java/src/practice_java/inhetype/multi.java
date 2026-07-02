package practice_java.inhetype;
class a{
	int a=10;
}
class b extends a {
	int b=20;
}
class c extends b{
	int c=30;
}

public class multi {

	public static void main(String[] args) {
		c ob1=new c();
		System.out.println(ob1.b);
		System.out.println(ob1.c);
		System.out.println(ob1.a);
	}

}          //it contain one superclass and two sub classes with relation to another class (class connectivity)
