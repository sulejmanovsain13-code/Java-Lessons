public class Lesson2{
	static public void main(String[] args){
		int n = 50;
		long a = 0, b = 1;
		System.out.println(a);
		System.out.println(b);

		for(int i = 2; i<n; i++){
			long c = a + b;
			System.out.println(c );
		    a = b;
		    b = c;
		}

	}
}
