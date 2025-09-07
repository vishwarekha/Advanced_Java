package PredicateExample1;

import java.util.function.Predicate;

public class Test {
	
	public static void main(String args[]) {		
		//To display the string that is having the length greater than 5
		String[] strArray= {"Vishwarekha","Divya","Anusha","Evangline","Swathi","Sandya","Prathiba"};
		
		//Predicate is predefined functional interface which is having predefined method called test
		//Suppose if we convert the test method as lambda expression and pass it predicate object then the code will look like
		
		Predicate<String> p=str->str.length()>5;
		//Predicate<String> p=str->str.length()%2==0;
		for(String str:strArray) {
		if (p.test(str)) // test method return type is boolean so it returns true/false value
		System.out.println(str);
		
		}
	}

}
