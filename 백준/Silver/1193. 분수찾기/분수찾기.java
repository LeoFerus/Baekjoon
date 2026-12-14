
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();

		int d = 1;
		while (x > d) {
			x -= d;
			d++;
		}
		int top, bottom;
		if (d % 2 == 0) {
			top = x;
			bottom = d + 1 - x;
		} else {
			top = d + 1 - x;
			bottom = x;
		}
			System.out.println(top + "/" + bottom); 
			sc.close();
		
	}
}