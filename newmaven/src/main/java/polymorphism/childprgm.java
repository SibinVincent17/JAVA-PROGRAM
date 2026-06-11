package polymorphism;

public class childprgm extends parentprgm{
	
	public void addNumber(int a, int b) {
		super.addNumber(3, 3);
		System.out.println("Child");
		int c = a+b;
		System.out.println("sum =" + c);
	}
	public static void main(String[] args) {
		
		//childprgm obj = new childprgm();
		//obj.addNumber(5, 5);
		
		parentprgm obj1 = new childprgm ();
		obj1.addNumber(7, 7);
	}
	}

