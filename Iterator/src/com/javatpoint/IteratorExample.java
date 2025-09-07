package com.javatpoint;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> cars=new ArrayList<String>();
		cars.add("ford");
		cars.add("bmw");
		cars.add("audi");
		cars.add("hyundai");
	
		System.out.println(cars);
		
		Iterator <String>it =cars.iterator();
		
		//if you want to print only first item then use
		System.out.println("first value of cars----->"+it.next());
		
		
		while(it.hasNext()) {
			System.out.println("Iterating cars using iterator"+" "+it.next());
			
		}
	}

}
