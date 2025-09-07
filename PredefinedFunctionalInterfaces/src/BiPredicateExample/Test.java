package BiPredicateExample;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;

//To check whether sum of the nos r even r not

public class Test {
	public static void main(String args[]) {
		
		BiPredicate<Integer,Integer> p= (a,b)->(a+b)%2==0;
		System.out.println(p.test(6, 4));
		System.out.println(p.test(8, 7));
		
		
		//BiFunction<Integer,Integer,Integer> f=(c,d)->(c+d)%2;
		//System.out.println(f.apply(8,7));
		
		
	}

}
