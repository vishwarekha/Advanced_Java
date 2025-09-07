package PrimitiveTypesExample;

import java.util.function.BinaryOperator;
import java.util.function.IntBinaryOperator;
import java.util.function.IntToDoubleFunction;
import java.util.function.IntUnaryOperator;
import java.util.function.ToIntFunction;

public class Test {
	public static void main(String args[]) {
		
		ToIntFunction<String> f1=s->s.length();        // return type int , input type string
		System.out.println(f1.applyAsInt("Rekha"));
		
		
		IntToDoubleFunction f2=i->Math.sqrt(i);
		System.out.println(f2.applyAsDouble(9));
		
		
		IntUnaryOperator f3=i->i*i;
		System.out.println(f3.applyAsInt(5));
		
		BinaryOperator<String> f4=(s1,s2)->s1+s2;
		System.out.println(f4.apply("Vishwa","Rekha"));
		
		IntBinaryOperator f5=(i1,i2)->i1*i2;
		System.out.println(f5.applyAsInt(10, 20));
		
		IntUnaryOperator f6=i->i+1;
		System.out.println(f6.applyAsInt(4));
		
		System.out.println("Function chaining "+f3.andThen(f6).applyAsInt(4));
		
	}
}
