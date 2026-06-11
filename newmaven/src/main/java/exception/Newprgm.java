package exception;

public class Newprgm {

	public static void main(String[] args) {
		try {
			int a, b;
			a = 5;
			b = 0;
			float division = 5/0;
			System.out.println ("" +division);
	}
		//catch(ArithmeticException s) {
			//System.out.println ("sibin" + s);
		//}
		finally {
			System.out.println ("sibin");
		}
	}
}
