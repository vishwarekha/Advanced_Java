package DefaultMethodExample;

public class Test implements I1,I2{
	public void m1() {
		System.out.println("Our own m1 method");
	}
	public static void main (String []args) {
	Test t1=new Test();
	t1.m1();
	}
}
