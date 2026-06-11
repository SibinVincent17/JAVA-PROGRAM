package aggregation;

public class student {
	int x;
	int y;
	school obj; // aggregation method
	public student (int x, int y, school obj) {
		this.x =x;
		this.y =y;
		this.obj =obj;
	}
	public void print() {
		System.out.println("x" +x);
		System.out.println("y" +y);
		System.out.println("a" +obj.a);
		System.out.println("b" +obj.b);
	}

	public static void main(String[] args) {
		school obj1 = new school(5, 5);
		student obj2 = new student(2,3,obj1);
		obj2.print();

	}

}
