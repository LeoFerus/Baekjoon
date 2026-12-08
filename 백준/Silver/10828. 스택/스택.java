
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;
 
public class Main {
	   static class Stack {
	        int[] arr = new int[10000];  
	        int top = 0;                 
	                                    

	        void push(int x) {
	            arr[top] = x;           
	            top++;                  
	        }

	        int pop() {
	            if (isEmpty()) return -1; 
	            top--;                    
	            return arr[top];          
	        }                            

	        int size() {
	            return top;              
	        }

	        boolean isEmpty() {
	            return top == 0;
	        }

	        int peek() {
	            if (isEmpty()) return -1;
	            return arr[top - 1];      
	        }
	    }
	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();                    
	        Stack s = new Stack();               

	        for (int i = 0; i < n; i++) {
	            String cmd = sc.next();              

	            switch (cmd) {
	                case "push":
	                    s.push(sc.nextInt());       
	                    break;
	                case "pop":
	                    System.out.println(s.pop());             
	                    break;
	                case "size":
	                    System.out.println(s.size());
	                    break;
	                case "empty":
	                    System.out.println(s.isEmpty() ? 1 : 0);
	                    break;
	                case "top":
	                    System.out.println(s.peek());             
	                    break;
	            }
	        }
	        sc.close();
	    }
	}