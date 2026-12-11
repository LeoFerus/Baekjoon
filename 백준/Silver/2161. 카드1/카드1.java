
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;
 
public class Main {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();                    
	        
	        List<Integer> num = new ArrayList<>(n);
	        
	        for(int i = 0;i<n; i++) {
	        	num.add(i+1);
	        }
	        
	     
	        StringBuilder sb = new StringBuilder();
	        while (num.size() != 1) {
	            sb.append(num.remove(0)).append(' ');      
	            num.add(num.remove(0));                    
	        }
	        sb.append(num.get(0));                         

	        System.out.println(sb);
	        sc.close();
	}
}