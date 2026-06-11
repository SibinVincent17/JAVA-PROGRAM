package multipleinheritance;

public class child implements parent, parent1 {
	public void book() {
		System.out.println("Macbeth");
	}

	public static void main(String[] args) {
		child obj = new child();
		obj.addNum();
		obj.address();
		obj.book();
		obj.addSum();
		obj.details();

	}

	@Override
	public void details() {
		System.out.println("Sibin");
		
	}

	@Override
	public void address() {
		System.out.println("vincent");
		
	}

	@Override
	public void addNum() {
		System.out.println("Marist tra 23 d");
		
	}

	@Override
	public void addSum() {
		System.out.println("Thanagsseri");
		
	}

}
