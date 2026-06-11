package abstraction;

public class child1 implements parents1 {
	public void address () {
		System.out.println("Maris tra 23d");
	}

	public static void main(String[] args) {
		child1 obj = new child1 ();
		obj.addNum();
		obj.address();
		obj.addSum();

	}

	@Override
	public void addNum() {
		System.out.println("Sibin Vincent");
		
	}

	@Override
	public void addSum() {
		System.out.println("Full Details");
		
	}

}
