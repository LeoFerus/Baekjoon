
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		
		int box[][] = new int [x][2];
		
		for(int i = 0; i<x; i++) {
			for(int j = 0; j<2; j++) {
				box[i][j] = sc.nextInt();
			}
		}
		Arrays.sort(box,(a,b)-> {
			if(a[1]==b[1]) {
				return a[0] - b[0];
			}
			return a[1] - b[1];
		});
		for(int i = 0; i<x; i++) {
			for(int j = 0; j<2; j++) {
				System.out.print(box[i][j]+" ");
			}
			System.out.println();
		}
		
			sc.close();
		
	}
}