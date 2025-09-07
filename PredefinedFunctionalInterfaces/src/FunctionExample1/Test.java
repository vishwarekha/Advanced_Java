package FunctionExample1;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Test {
	//class with fn,predi,consumer

	public static void main(String args[]) {

		Function<Student, String> f = s -> {

			int marks = s.marks;

			String grade = "";

			if (marks >= 80) {
				grade = "A (Distinction)";
			} else if (marks >= 60) {
				grade = "B (First class)";
			}

			else if (marks >= 40) {
				grade = "C (Second class)";

			}

			else if (marks >= 30) {
				grade = "D (Third class)";
			} else {
				grade = "E (Failed)";
			}
			return grade;

		};
		
		Predicate<Student> p=s->s.marks>=65;
		
		Consumer<Student> c= s1->{
				System.out.println("Student:"+s1.name);
				System.out.println("Mark:"+s1.marks);
				System.out.println("Grade:"+f.apply(s1));
				System.out.println();
				
		};
		
		Student[] s= {
				(new Student("Anusha",100)),
				(new Student("Divya",80)),
				(new Student("Evangeline",60)),
				(new Student("Prachi",40)),
				(new Student("Pavithra",20))
		};		
		
		for(Student s1:s) {
			if(p.test(s1)) {
				c.accept(s1);
			}
		}

	}

}
