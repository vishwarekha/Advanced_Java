package FunctionChainingExample;

import java.util.function.Function;

public class Test {
	public static void main(String args[]) {
		
		Function<Integer,Integer> f1=i->2*i;
		Function<Integer,Integer> f2=i->i*i*i;
		System.out.println("Result using andThen "+f1.andThen(f2).apply(2));//first executes f1 then f2
		System.out.println("Result using compose "+f1.compose(f2).apply(2));//first executes f2 then f1
		
		
	}

}
