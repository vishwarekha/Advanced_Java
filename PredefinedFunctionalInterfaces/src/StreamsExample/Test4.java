package StreamsExample;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Test4 {
	
	public static void main(String args[]) {
		
		ArrayList<String> sortingByLength=new ArrayList<String>();
		sortingByLength.add("AA");
		sortingByLength.add("AAAAA");
		sortingByLength.add("XXX");
		sortingByLength.add("A");
		sortingByLength.add("AAAA");
		sortingByLength.add("AAA");
		
		Comparator<String> c= (s1,s2)->{
			int l1=s1.length();
			int l2=s2.length();
			if(l1<l2) {
				return -1;
			}
			else if(l1>l2) {
				return 1;
			}
			else 
				return s1.compareTo(s2);
		
				
		};
		
		List<String> sortedList=sortingByLength.stream().sorted(c).collect(Collectors.toList());
		System.out.println(sortedList);
		
	}

}
