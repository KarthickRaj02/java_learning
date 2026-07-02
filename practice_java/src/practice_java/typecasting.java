package practice_java;

public class typecasting {
	public static void main(String[] args) {
		//widening casting
		
		int myint=25;
		double mydouble=myint;
		System.out.println(myint);
		System.out.println(mydouble);
		
		//narrowing casting
		
		double minedouble=31.0;
		int mineint=(int)minedouble;
		System.out.println(minedouble);
		System.out.println(mineint);
		//ex
		int totalmark=500;
		int score=410;
		double percentage=(double) score/totalmark*100;
		System.out.println(percentage);
	}

}
