package Datadriven;

public class NumberofChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int v=0;
		int cons=0;
		String s="Nive";
		int len= s.length();
		System.out.println(len);
	for (int i=0;i<len;i++)
	{
		char c= s.charAt(i);
		
		if((c>='a'&&c<='z')||(c>='A'&&c<='z'))
		{
			if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||
					c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
			{
				v++;
			}
			else
			{
				cons++;
			}
			
		}
		
	}
	System.out.println(v);
	System.out.println(cons);
	}

}
