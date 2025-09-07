package ConsumerChainingExample;

import java.util.function.Consumer;

public class Test {

	public static void main(String args[]) {
		Consumer<Movie> c1=m1->System.out.println(m1.name+" has released ");
		Consumer<Movie> c2=m1->System.out.println(m1.name+" has got flopped");
		Consumer<Movie> c3=m1->System.out.println(m1.name+" got saved into database");
		Consumer<Movie> cc=c1.andThen(c2).andThen(c3);
		
		Movie m1=new Movie("Spider");
		cc.accept(m1);
	}
	
	
	
}
