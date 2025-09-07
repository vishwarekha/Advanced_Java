package StreamsExample;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test3 {

	public static void main(String args[]) {
		ArrayList<Integer> al1=new ArrayList<Integer>();
		al1.add(50);
		al1.add(10);
		al1.add(35);
		al1.add(78);
		al1.add(40);
		System.out.println("List1 items: "+al1);
		List<Integer> sortedListAsc=al1.stream().sorted().collect(Collectors.toList());
		System.out.println("Sorted List1 by Asc: "+sortedListAsc);
		
		List<Integer> sortedListDesc=al1.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println("Sorted List1 by Desc: "+sortedListDesc);
		
		
		
		ArrayList<String> al2=new ArrayList<String>();
		al2.add("vishwarekha");
		al2.add("divya");
		al2.add("anusha");
		al2.add("sandya");
		al2.add("prathiba");
		al2.add("abirami");
		al2.add("durga");
		al2.add("maheswari");
		al2.add("jayashree");
		al2.add("supriya");
		al2.add("nivedha");
		al2.add("sheeba");
		al2.add("martina");
		al2.add("meenakshi");
		al2.add("sasipriya");
		al2.add("prachi");
		al2.add("pavithra");
		al2.add("faradh");
		System.out.println("Sorted List2 "+al2);
		List<String> sortedListStringAsc=al2.stream().sorted().collect(Collectors.toList());
		System.out.println("Sorted List2 by Asc: "+sortedListStringAsc);
		
		List<String> sortedListStringDesc=al2.stream().sorted((s1,s2)->s2.compareTo(s1)).collect(Collectors.toList());
		System.out.println("Sorted List2 by Desc: "+sortedListStringDesc);
		
		List<String> newsortedListStringDesc=al2.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(">>>>>>>>>New Way Sorted List2 by Desc: "+newsortedListStringDesc);
		
		
	}
	
	
	
	
	
}
