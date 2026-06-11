package exception;

public class Exception2 {

	public static void main(String[] args) {
		int age = 15;
		System.out.println("age difference");
		if(age>18) {
			System.out.println("Qualified");
		}
		else {
			throw new ArithmeticException ("not qualified");
		}
		}

	}


