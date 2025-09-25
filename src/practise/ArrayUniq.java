package practise;

public class ArrayUniq {

	public static void main(String[] args) {
		//{4,5,7,6,3,7,4,9,6,5,6,5}
		int[]arr={4,5,7,6,3,7,4,9,6,5,6,5};
		System.out.println("Unique number in array are:");
		
		for (int i=0; i<arr.length; i++)
		{
			int count = 0;
			for (int j=0; j< arr.length; j++) {
				if (arr [i] == arr[j]) {
					
					count++;
				}
			}
			if (count == 1) {
				System.out.println(arr[i] + "");
			}
		}

	}

}
