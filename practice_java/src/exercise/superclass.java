package exercise;
class person{
	String name;
	person(String name) {
		this.name=name;
	}
}
class employee extends person{
	employee() {
		super("karthi");
	}
}
public class superclass {

	public static void main(String[] args) {
		employee e1=new employee();
		System.out.println(e1.name);
	}
}
