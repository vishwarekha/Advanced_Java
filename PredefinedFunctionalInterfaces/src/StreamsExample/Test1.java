package StreamsExample;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Test1 {
	
	public static void main(String args[]) {
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(0);
		al.add(10);
		al.add(25);
		al.add(30);
		al.add(45);
		al.add(50);
		System.out.println("List values: "+al);
		
		List<Integer> evenList=al.stream().filter(i->i%2==0).collect(Collectors.toList());
		System.out.println("evenList:"+evenList);
	}

}
