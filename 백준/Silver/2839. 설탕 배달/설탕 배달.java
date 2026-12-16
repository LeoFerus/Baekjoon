
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;

public class Main {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();             
        int count = 0;                    

        while (n >= 0) {                   
            if (n % 5 == 0) {             
                count += n / 5;            
                System.out.println(count);
                return;                   
            }
            n -= 3;                       
            count++;                       
        }

        System.out.println(-1);            
        sc.close();
		
	}
}