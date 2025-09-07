package StreamsExample;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Test2 {
	
	public static void main(String args[]) {
		ArrayList<Integer> marks=new ArrayList<Integer>();
		marks.add(60);
		marks.add(25);
		marks.add(70);
		marks.add(15);
		marks.add(80);
		System.out.println("List values: "+marks);
		
		List<Integer> updatedMarks=marks.stream().map(i->i+2).collect(Collectors.toList());
		System.out.println("updated marks: "+updatedMarks);
		
		long noOfFailedStudents=marks.stream().filter(m->m<35).count();
		System.out.println(noOfFailedStudents);
		
	}

}
