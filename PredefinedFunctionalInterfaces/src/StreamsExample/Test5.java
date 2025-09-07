package StreamsExample;

import java.util.ArrayList;

public class Test5 {

	public static void main(String args[]) {
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(50);
		al.add(20);
		al.add(150);
		al.add(70);
		al.add(60);
		
		System.out.println("List elements: "+al);
		
		Integer minElement=al.stream().min((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("minElement="+minElement);
		
		Integer maxElement=al.stream().max((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("maxElement="+maxElement);
		
		Integer minElementDsc=al.stream().min((s1,s2)->-s1.compareTo(s2)).get();
		System.out.println("minElementDsc="+minElementDsc);
		
		Integer maxElementDsc=al.stream().max((s1,s2)->-s1.compareTo(s2)).get();
		System.out.println("maxElementDsc="+maxElementDsc);
	}
	
	
} 
// 20,50,60,70,150  min 20 max 150
//150,70,60,50,20   min 150 max 20

