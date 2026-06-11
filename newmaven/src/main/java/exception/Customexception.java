package exception;

public class Customexception {

	public static void main(String[] args) throws VoteException {
		int age = 5;
		System.out.println("voting difference");
		if(age>18) {
			System.out.println("Qualified");
		}
		else {
			throw new VoteException ("not qualified");
		}

	}

}
