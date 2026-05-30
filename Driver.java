public class Driver{
	public static void main(String [] args) {
		Polynomial p = new Polynomial();
		System.out.println(p.evaluate(3));
		double [] c1 = {6,2,1,5};
		int [] e1 = {0,1,2,4};
		Polynomial p1 = new Polynomial(c1,e1);
		double [] c2 = {1,-2,3,3,-9};
		int [] e2 = {0,2,3,6};
		Polynomial p2 = new Polynomial(c2,e2);
		Polynomial s = p1.add(p2);
		System.out.println("s(0.1) = " + s.evaluate(0.1));
		if(s.hasRoot(1))
			System.out.println("1 is a root of s");
		else
			System.out.println("1 is not a root of s");
		double [] c3 = {2, 5, -2};
		int [] e3 = {1, 2, 4};
		Polynomial p3 = new Polynomial(c3,e3);
		double [] c4 = {3, 8, 6, 3};
		int [] e4 = {0, 1, 3, 5};
		Polynomial p4 = new Polynomial(c4,e4);
		Polynomial t = p3.multiply(p4);
		System.out.println("t(0.2) = " + t.evaluate(0.2));
		if (t.hasRoot(2)) {
			System.out.println("2 is a root of t");
		}
		else {
			System.out.println("2 is not a root of t");
		}
	}
}