package stringpackage;

public class Stringclass {

	public static void main(String[] args) {
		String s = "Java";
		// length of string
		System.out.println (s.length ());
		// string equals
		String s1 = "java";
		String s2 = "Java";
		String s3 = "java";
		System.out.println (s1.equals(s2)); // false
		System.out.println (s2.equals(s3)); // false
		// equals IgnoreCase
		String a1 = "java";
		String b2 = "Java";
		String c3 = "java";
		System.out.println (a1.equalsIgnoreCase(c3)); // true
		System.out.println (b2.equalsIgnoreCase(c3)); // true

	}

}
