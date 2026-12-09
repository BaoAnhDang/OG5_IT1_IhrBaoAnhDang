package fibonacci;

public class Fibonacci {

	public int fibonacci(int n) {

		if(n == 0) {
			return 1;
		} else
			return n * fibonacci(n - 1);
	}
}