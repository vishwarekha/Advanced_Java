package StreamsExample;

import java.util.ArrayList;
import java.util.function.Consumer;

public class Test6 {

	public static void main(String args[]) {
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(8);
		al.add(2);
		al.add(6);
		al.add(4);
		al.add(0);
		
		System.out.println("ArrayElments: "+al);
		
		for(Integer i1:al) {
			System.out.println("using for loop "+i1);
		}
		
		al.stream().forEach(System.out::println);
		
		Consumer<Integer> c= (x1)->{
				System.out.println("the square value of x1 "+(x1*x1));
		};
		
		al.stream().forEach(c);
		
		ArrayList<Integer> l=new ArrayList<Integer>();
		l.add(18);
		l.add(12);
		l.add(16);
		l.add(14);
		l.add(10);
		
		Integer[] i=l.stream().toArray(Integer[]::new);
		for(Integer i1:i) {
			System.out.println("toArray elements"+i1);
		}
		
	}
	
	
	
}
