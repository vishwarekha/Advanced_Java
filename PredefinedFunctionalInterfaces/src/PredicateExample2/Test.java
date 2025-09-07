package PredicateExample2;

import java.util.ArrayList;
import java.util.function.Predicate;

public class Test {
	
	public static void main(String args[]) {
		
		ArrayList<Employee> al=new ArrayList<Employee>();
		al.add(new Employee("Rekha",1000.00));
		al.add(new Employee("Prathiba",2000.00));
		al.add(new Employee("Sandya",3000.00));
		al.add(new Employee("Sunny",4000.00));
		al.add(new Employee("Bunny",5000.00));
		
		Predicate<Employee> p=emp->emp.salary>3000;
		for(Employee emp:al) {
			if(p.test(emp)) {
				System.out.println(emp.name+":"+emp.salary);
			}
		}
		
	}

}
