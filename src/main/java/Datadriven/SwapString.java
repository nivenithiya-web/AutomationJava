package Datadriven;

public class SwapString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="Nive";
		String s2="Siva";
		String s3=" ";
		
		//s3=s1;
		//s1=s2;
		//s2=s3;
		
		s1=s1+s2;//Nivesiva
		s2=s1.substring(0,s1.length()-s2.length());
		s1=s1.substring(s2.length());
		

		System.out.println("s3:"+s3);
		System.out.println("s1:"+s1);
		System.out.println("s2:"+s2);
	
	}
	
	

}
