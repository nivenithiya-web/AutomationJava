package Datadriven;

public class CapitalCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		String s="NiveSiva";
		int upper=0;
		int lower=0;
		
		String res=" ";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='A'&&ch<='Z')
			{
				res=res+(char)(ch+32);
			}
			else
			{
				res=res+(char)(ch-32);	}
		}
		System.out.println("result:"+res);
	//	System.out.println("lower:"+low);
	}

}
