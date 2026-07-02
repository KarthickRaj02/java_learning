package practice_java;
//import java.util.Scanner;
public class stringfunctions{
	public static void main(String[] args) {
		String str="karthick raj";
		System.out.println(str.length());            //str fun
		System.out.println(str.toUpperCase());       //str fun
		System.out.println(str.toLowerCase());       //str fun
		int name=str.indexOf("raj");                 //str fun
//		System.out.println(str.charAt(name));
		System.out.println(str.charAt(name+1));
		System.out.println(str.charAt(name+2));
//		Scanner sc=new Scanner(System.in);
//		int n=sc.nextInt();
//		for (int i=0;i<=n;i++) {
//			System.out.println(str.charAt(name+i));
//		}
		String str1="karthick raj";
		String str2="KARTHICK RAJ";
		System.out.println(str.equals(str1));      //str fun true or false
		System.out.println(str.equals(str2));      
		
		String str3="         karthick raj          ";
		System.out.println(str3.trim());    
		
		//concatenation
		
		String a="karthick";
		String b="raj";
		System.out.println(a+b);             //simple + function
		System.out.println(a.concat(b));        //using concat() function
		
		int x = 10;
		int y = 20;
		int z = x + y;
		System.out.println(z);

		String i="10";
		String j="20";
		String k=i+j;
		System.out.println(k);
		
		//special characters
		String txt = "We are the so-called \"Vikings\" from the north.";  // \" is put (")
		System.out.println(txt);
		String txt1="We are the so-called \'Vikings\' from the north.";  // \' is put (')
		System.out.println(txt1);
		String txt2 = "The character \\ is called backslash.";
		System.out.println(txt2);
		String txt3= "hi hello im karthick raj\nvaigai college of engineering";
		System.out.println(txt3);
	}
}
