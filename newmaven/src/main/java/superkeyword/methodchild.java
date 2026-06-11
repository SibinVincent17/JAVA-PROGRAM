package superkeyword;

public class methodchild extends methodparent {
	public void getName(String name) {
		System.out.println ("Child name :" + name);
		super.getName("Vincent");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		methodchild obj = new methodchild ();
		obj.getName("Sibin");

	}

}
