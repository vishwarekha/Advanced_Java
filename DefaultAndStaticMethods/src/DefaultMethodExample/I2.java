package DefaultMethodExample;

public interface I2 {

	default void m1() {
		System.out.println("Inside interface I2 method");
	}
	
}
