
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.*;
import java.util.Set;
 
public class Main {
	static class Queue{
		int arr[] = new int[10000];
		int head = 0;
		int tail = 0;
		
		void push(int x) {
			
			arr[tail] = x; 
			tail++;
		}
		
		int pop() {
			if(isEmpty())return -1;
			int v = arr[head];
			head++;
			return v; 
		}
		
		int size() {
			return tail -head;
		}
		
		boolean isEmpty() {
			return head == tail;
		}
		
		int front() {
			if(isEmpty())return -1;
			return arr[head]; 
		}
		
		int back() {
			if(isEmpty()) return -1;
			return arr[tail - 1];
		}
	}
	public static void main(String[] args) {
		

		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		Queue q = new Queue();
		
		for(int i = 0; i< n ; i++) {
			String command = sc.next();
			
			switch(command) {
			case "push":
				q.push(sc.nextInt());
				break;
			case "pop":
				System.out.println(q.pop());
				break;
			case "size":
				System.out.println(q.size());
				break;
			case "empty":
				System.out.println(q.isEmpty() ? 1:0);
				break;
			case "front":
				System.out.println(q.front());
				break;
			case "back":
				System.out.println(q.back());
				break;
			}
		}
		
		sc.close();
		
		
		
		
	}
}