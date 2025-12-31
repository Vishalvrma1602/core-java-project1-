package MyCode;
import java.util.*;

public class array {
	public static void main(String[] args) {
//		int[] arr = {1, 2, 3, 4, 5};
//		
//		for(int i = 0; i <= arr.length; i++) {
//			System.out.println(arr[i]);
//		}
		
//		List<Integer> arr1= new ArrayList<>(); // raper
//		
//		arr1.add(1);
//		arr1.add(2);
//		arr1.add(3);
//		arr1.add(4);
//		arr1.add(5);
//		arr1.add(6);
//		
//		for(int i = 0; i <= arr1.size(); i++) {
//			System.out.println(arr1.get(i));
//		}
		
		
		Map<String, Integer> marks = new HashMap<>();
		
		marks.put("Aman", 100);
		marks.put("Rahul", 90);
		
		for(Map.Entry<String, Integer> entry : marks.entrySet()) {
			System.out.print(entry.getKey()+ " " );
			System.out.print(entry.getValue()+ " ");
			
		}
		
	}
}
