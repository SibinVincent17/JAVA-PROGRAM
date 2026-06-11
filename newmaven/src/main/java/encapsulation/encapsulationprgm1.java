package encapsulation;

public class encapsulationprgm1 {
	private char name;
	private int age;
	
	public void set (char name , int age) {
		this.name = name;
		this.age = age;
	}
	public void setter() {
		System.out.println("name age= " +name +" "+age);
	}

}
