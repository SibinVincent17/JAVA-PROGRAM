package singleinheritance;

public class childinheritance extends parentinheritance {
	public void single () {
		System.out.println ("Child class");
	}

	public static void main(String[] args) {
		childinheritance obj = new childinheritance ();
		obj.add(4, 5);
		obj.single();

	}

}
