package BiConsumerExample;

import java.util.ArrayList;
import java.util.function.BiConsumer;

public class Test {
	
	public static void main(String args[]) {
		
		ArrayList<Employee> l=new ArrayList<Employee>();
		populate(l);
		BiConsumer<Employee,Double>c=(e,d)->e.salary=e.salary+d;
		for(Employee e:l) {
			c.accept(e,800.0);
			System.out.println("Employee Name: "+e.name);
			System.out.println("Employee Salary: "+e.salary);
		}
		
			
	}
	
	public static void populate(ArrayList<Employee> l) {
		l.add(new Employee("rekha",10000.0));
		l.add(new Employee("anusha",20000.0));
		l.add(new Employee("pavithra",30000.0));
	}

}
