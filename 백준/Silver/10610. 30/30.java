
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;
 
public class Main {

	public static void main(String[] args) {
		
        Scanner sc = new Scanner(System.in);
        String s = sc.next(); 
        char[] digits = s.toCharArray();           
        Arrays.sort(digits);                       

        int sum = 0;
        for (char c : digits) {
            sum += c - '0';                       
        }

        if (digits[0] == '0' && sum % 3 == 0) {    
            StringBuilder sb = new StringBuilder(new String(digits)); 
            System.out.println(sb.reverse());     
        } else {
            System.out.println(-1);              
        }
        sc.close();
	}
}