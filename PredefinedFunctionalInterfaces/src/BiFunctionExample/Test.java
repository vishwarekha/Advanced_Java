package BiFunctionExample;

import java.util.ArrayList;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;

public class Test {

	public static void main(String args[]) {
		
		BiFunction<Integer,String,Employee> f=(eno,name)->new Employee(eno,name);	
		
		
		ArrayList<Employee> al=new ArrayList<Employee>();
		al.add(f.apply(100,"rekha"));
		al.add(f.apply(200, "anusha"));
		al.add(f.apply(300, "divya"));
		al.add(f.apply(400, "martina"));
		
		for(Employee e:al) {
			System.out.println("Employee no: "+e.eno);
			System.out.println("Employee name: "+e.name);
			System.out.println();
		}
		
			
	}
	
}
