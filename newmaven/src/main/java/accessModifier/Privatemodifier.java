package accessModifier;

public class Privatemodifier {
	private void getName (String name) {
		System.out.println ("private access " + name);
	}

	public static void main(String[] args) {
		Privatemodifier obj = new Privatemodifier();
		obj.getName("Sibin");
		

	}

}
