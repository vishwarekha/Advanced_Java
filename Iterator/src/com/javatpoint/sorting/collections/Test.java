package com.javatpoint.sorting.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
public static void main(String args[]) {
	ArrayList<Integer> al=new ArrayList<Integer>();
	al.add(65);
	al.add(20);
	al.add(0);
	al.add(95);
	al.add(10);
	al.add(35);
	System.out.println("Arraylist elements before sorting:"+al);
	
	//using lambda expression
	//Comparator c=(I1<I2)->(I1<I2)?-1?(I1>I2)?1:0;
	//Collections.sort(al,c);
	Collections.sort(al,new MyComparator());
	
	System.out.println("Arraylist elements after sorting:"+al);
	
	//using stream and method reference concept
	al.stream().forEach(System.out::println);
	List<Integer> al2=al.stream().filter(i->i%2==0).collect(Collectors.toList());
	System.out.println("Even numbers in al2 list are"+al2);
}
	
	



	
}
