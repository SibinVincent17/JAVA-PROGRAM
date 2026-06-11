package superkeyword;

public class child extends parent {
int age = 15;
public void getAge() {
	System.out.println ("child age :" + age);
	System.out.println ("parent age :" + super.age);
}
	public static void main(String[] args) {
child obj = new child ();
obj.getAge();
	}

}
