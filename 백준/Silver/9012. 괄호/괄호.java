
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;
 
public class Main {

	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();                    
	        
	        String str ="";
	        
	        int prevLen = 0;
	        
	        for(int i = 0; i<n; i++) {
	        	
	        	str = sc.next();
	       
	        	prevLen =0;
	        	while(prevLen != str.length() ) {
	        		prevLen = str.length();
	        		str = str.replace("()","");
	        		
	        	 
	        		
	        		
	        	}
	        	
	        	if(prevLen ==0) {
	        		System.out.println("YES");
	        	}
	        	else{System.out.println("NO");
	        		
	        	}
	        	
	        	
	        	
	        }
	    }
	}