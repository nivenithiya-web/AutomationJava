package Datadriven;

import java.util.HashMap;

public class DuplicateCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s="a2b3c4"; //aaabbbbccccc
		
		for(int i=0;i<s.length();i++)
		{
			if(Character.isAlphabetic(s.charAt(i)))
			{
				System.out.println(s.charAt(i));
			}
			else
			{
				int count= Character.getNumericValue(s.charAt(i));
				//System.out.println(count);
			
				for(int j=1;j<count;j++)
				{
					System.out.println(s.charAt(i-1));
				}
			}
		}
		
		
		

}
}
