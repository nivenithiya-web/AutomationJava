package Datadriven;

import java.util.HashMap;

public class Duplicatechar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String s="Selenium";
		HashMap<Character,Integer> map= new HashMap<>();
		char[] ch=s.toCharArray();
		
		for(char c:ch)
		{
			if(map.containsKey(c))
			{
				map.put(c, map.get(c)+1);
			}
			else
			{
				map.put(c, 1);
			}
		}
		
		for(HashMap.Entry<Character,Integer>entry: map.entrySet())
		{
			if(entry.getValue()>1)
			{
				System.out.println("Duplicate key:"+ entry.getKey() +
						"Duplicate Value:"+ entry.getValue() );
			}
		}
	}

}
