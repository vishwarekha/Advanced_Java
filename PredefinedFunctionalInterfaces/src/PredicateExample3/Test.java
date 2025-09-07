package PredicateExample3;

import java.util.function.Predicate;


//PREDICATE JOINING

public class Test {
	
	public static void main(String args[]) {
		int x[]= {5,10,15,20,25,30,35,40,45};
		
		Predicate<Integer> p1=i->i%2==0;
		Predicate<Integer> p2=i->i>10;
		System.out.println("Displaying even number AND greater than ten");
		
		for(Integer x1:x) {
			if(p1.and(p2).test(x1)) {
				System.out.println(x1);
			}
			}
		System.out.println("Displaying even number OR greater than ten");
			for(Integer x1:x) {
				if(p1.or(p2).test(x1)) {
					System.out.println(x1);
				}
				}
			
		System.out.println("Displaying a number that is NOT even number");
			for(Integer x1:x) {
				if(p1.negate().test(x1)) {
					System.out.println(x1);
			}
			}
			
		System.out.println("Displaying a number that is NOT greater than ten");
		    for(Integer x1:x) {
		    	if(p2.negate().test(x1)) {
		    		System.out.println(x1);
		    	}
		    }
	}

}
