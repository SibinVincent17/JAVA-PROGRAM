package accessModifier;

public class protectedModifier {
	protected void getName (String name) {
		System.out.println ("" + name);
	}

	public static void main(String[] args) {
		protectedModifier obd = new protectedModifier ();
		obd.getName("Sibin");


	}

}
