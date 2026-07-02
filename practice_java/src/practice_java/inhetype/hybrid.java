package practice_java.inhetype;

class college1{
	void cse() {
		System.out.println("student");
	}
}
class cls1 extends college1{
	void staff() { 
		System.out.println("mam");
	}
} 
class labor1 extends college1{
	void member() {
		System.out.println("ppl");
	}
}
class mgmt extends cls1{
	void office(){
		System.out.println("sir");
	}
}
public class hybrid {
	public static void main(String[] args) { 
	mgmt ob1=new mgmt();
	ob1.office();
	ob1.staff();
	ob1.cse(); 
	labor1 ob2=new labor1();
	ob2.member();
	ob2.cse();
	}
	
}                //it mixed with those three types
