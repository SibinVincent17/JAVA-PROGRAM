package exception;

public class Multipleprgm {

	public static void main(String[] args) {
		try {
			int a[]= new int [4] ;
			a[4] = 6/0;
		}
		//catch(ArithmeticException s) {
			//System.out.println("Sibin vincent");
		//}
		catch(ArrayIndexOutOfBoundsException v) {
			System.out.println("address");
		}
		catch(Exception z) {
			System.out.println("exception caught" +z);
		}

	}

}
