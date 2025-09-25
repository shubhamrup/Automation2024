package practise;

public class Primenumber {

	public static void main(String[] args) {
		System.out.println("Prime numbers from 1 to 20 are:");
		
		for (int num=2; num<=20; num++)
		{
			if (isPrime(num)) {
      System.out.println(num + "");
			}
		}

	}


public static boolean isPrime(int n) {
	if (n<2) return false;
	for (int i=2; i<=Math.sqrt(n); i++ ) {
		if (n%1 == 0) {
			return false;
		}
	}
	return true;
}}