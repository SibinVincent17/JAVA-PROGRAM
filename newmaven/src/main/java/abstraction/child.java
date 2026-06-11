package abstraction;

public class child extends parent{
	public void details () {
		System.out.println("full details");
	}

	public static void main(String[] args) {
		child obj = new child();
		obj.addNum();
		obj.add();
		obj.details();

	}

	@Override
	public void addNum() {
		System.out.println("Sibin vincent");
		
	}

}
