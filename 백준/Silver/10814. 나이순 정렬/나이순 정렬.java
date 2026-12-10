
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;
 
public class Main {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();                    
	        
	        List<String>[] byAge = new ArrayList[201];
	        for(int i =1 ; i<=200; i++) {
	        	byAge[i] = new ArrayList<>();
	        }
	        
	        for(int i = 0; i<n;i++) {
	        	int age = sc.nextInt();
	        	String name = sc.next();
	        	
	        	byAge[age].add(name);
	        	
	        }
	        
	        StringBuilder sb = new StringBuilder();
	        
	        
	        
	        for(int age = 1; age<=200;age++) {
	        	for(String name: byAge[age]) {
	        		sb.append(age).append(' ').append(name).append('\n'); 
	        	}
	        }
	        System.out.print(sb);;
	        sc.close();
	    }
	}