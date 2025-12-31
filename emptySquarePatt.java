package MyCode;
import java.util.*;

public class emptySquarePatt {
	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in)){
			System.out.print("enter a number hoe big empty square you want: ");
			int n = sc.nextInt();
			
			for(int i = 1; i <= n; i++ ) {
				for(int j = 1; j <= n; j++) {
					if(i == 1 || j == 1 || i == n || j == n) {
						System.out.print("* ");
					}else {
						System.out.print("  ");
					}
				}
			System.out.println();
			}
		}
	}
}
