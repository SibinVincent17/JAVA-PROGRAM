package multlevelinheritance;

public class son extends father {
	public void div (int a , int b) {
		System.out.println ("SON");
		int c = a/b;
		System.out.println ("division =" + c);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		son obj = new son ();
		obj.add(22 , 8);
		obj.sub(30 , 10);
		obj.div(6 , 3);

	}

}
