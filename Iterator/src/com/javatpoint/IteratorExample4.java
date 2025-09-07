package com.javatpoint;

import java.util.HashSet;
import java.util.Iterator;

public class IteratorExample4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashSet<Integer> hs=new HashSet<Integer>();
		hs.add(100);
		hs.add(101);
		hs.add(102);
		hs.add(103);
		hs.add(104);
		hs.add(105);
		System.out.println(hs);
		
		Iterator it=hs.iterator();
		
		while(it.hasNext()) {
			System.out.println("values"+it.next());
		}

	}

}
