package package_1;
import package2.vaathi;
import package2.vaathiyaar;
class teacher{
	public String tname="karthi";
}
class teacher1{
	private String tname="raj";
	void display() {
		System.out.println(tname);
	}
}
public class student extends vaathiyaar {
	public static void main(String[] args) {
		teacher t1=new teacher();
		teacher1 t2=new teacher1();
		System.out.println(t1.tname);
		t2.display();
		sir s1=new sir();
		System.out.println(s1.salary);
		vaathi v1=new vaathi();
		System.out.println(v1.salary);
		student s2=new student();
		System.out.println(s2.salary);
	}

}
