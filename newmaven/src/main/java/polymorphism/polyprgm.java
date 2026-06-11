package polymorphism;

public class polyprgm {
	public void getName() {
		System.out.println ("No parameters");
	}
	public void addNum(int a, int b) {
		int c = a+b;
		System.out.println (" " + c);
	}
	public void addNum(int q, int w, int e) {
		int r = q+w+e;
		System.out.println ("" + r);
	}

	public static void main(String[] args) {
		polyprgm obj = new polyprgm();
		obj.getName();
		obj.addNum(3, 5);
		obj.addNum(2, 5, 8);
		

	}

}
