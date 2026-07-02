package exercise;

class vehicle{
	String brand;
	int year;
	void startengin() {
		
	}
}
class car extends vehicle{
	String fueltype;
	void startengin() {
		System.out.println("car engin starts");
	}
	void drive(){
		System.out.println("car is drive");
	}
}
class truck extends vehicle{
	String loadcapacity;
	void startengin() {
		System.out.println("truck engin starts");
	}
	void haul() {
		System.out.println("truck is hauling");
	}
}
public class ex2 {
	public static void main(String [] args) {
		truck t1=new truck();
		t1.loadcapacity="100kg";
		t1.startengin();
		t1.haul();
		t1.brand="hero";
		t1.year=2004;
		System.out.println(t1.loadcapacity);
		System.out.println(t1.brand);
		System.out.println(t1.year);
		System.out.println();
		
		car c1=new car();
		c1.fueltype="petrol";
		c1.startengin();
		c1.drive();
		c1.brand="honda";
		c1.year=2005;
		System.out.println(c1.fueltype); 
		System.out.println(c1.brand);
		System.out.println(c1.year);
	}
}
