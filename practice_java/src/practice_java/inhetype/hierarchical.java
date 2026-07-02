package practice_java.inhetype;

class college{
	void cse() {
		System.out.println("student");
	}
}
class cls extends college{
	void staff() {
		System.out.println("mam");
	}
}
class labor extends college{
	void member() {
		System.out.println("ppl");
	}
}
public class hierarchical {
	public static void main(String[] args) {
	mgmt ob1=new mgmt();
	ob1.staff();
	ob1.cse();
	labor ob2=new labor();
	ob2.member();
	ob2.cse();
	}
	
}             //it contain one superclass and two different sub classes with relation to superclass
