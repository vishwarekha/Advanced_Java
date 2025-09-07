package com.javatpoint;

import java.util.HashMap;
import java.util.Iterator;

public class IteratorExample3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<Integer,String> hm=new HashMap<Integer,String>();
		
		hm.put(102,"audi");
		hm.put(103, "swift");
		
		hm.put(100,"ford");
		
		hm.put(104, "honda");
		hm.put(101, "bmw");
	
		
		System.out.println(hm);
		
				
		Iterator <Integer> it1=hm.keySet().iterator();
		
		Iterator <String>  it2=hm.values().iterator();
	
		
		while(it1.hasNext()) {
			int key=(int)it1.next();
			String value=(String)it2.next();
			System.out.println("Value:"+value);
			//System.out.println("Key :"+key+"    "+"Value:"+value);
			//System.out.println("Alternative way to print value without creation of it2   "+hm.get(key));
			//System.out.println("Entry set------------>"+hm.entrySet());
			
		}
		
		
	}

}
