package com.javatpoint;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class IteratorExample2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> numberList=new ArrayList<Integer>();
		numberList.add(2);
		numberList.add(4);
		numberList.add(6);
		
		
		System.out.println("numberList"+numberList);
		
		Iterator <Integer> it=numberList.iterator();
		
		// only to print 1st value in the array list
		
	    
	     	System.out.println("First value "+it.next());	
			it.remove();	
		System.out.println("list after removal of 1st element"+numberList);	
		
		numberList.add(1);
		System.out.println("Unsorted list after adding 1 "+numberList);
		Collections.sort(numberList);
		System.out.println("Sorted list after adding 1"+numberList);
		
		//replacing a value in array list replace 2 instead of 4
		
		numberList.set(1, 2);
		System.out.println("List after replacing the value"+numberList);
		
	}

}
