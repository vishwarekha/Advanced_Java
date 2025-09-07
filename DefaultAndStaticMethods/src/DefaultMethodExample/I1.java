package DefaultMethodExample;

public interface I1 {
	
	default void m1() {
		System.out.println("Inside interface I1 method");
	}

}
