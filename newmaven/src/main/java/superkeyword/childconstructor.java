package superkeyword;

public class childconstructor extends parentconstructor {
	public childconstructor (String name) {
		super("Vincent");
	System.out.println (name);
	}

	public static void main(String[] args) {
		childconstructor obj = new childconstructor ("Sibin");


	}

}
