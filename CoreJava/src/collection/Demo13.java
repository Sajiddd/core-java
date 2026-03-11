package collection;

import java.util.Stack;

public class Demo13 
{
	public static void main(String[] args)
	{
		/* Stack: 
		 * stack uses last in first out concept to store elements in it.
		 */
		Stack<String> stack=new Stack<String>();
		stack.push("book1");
		stack.push("book2");
		stack.push("book3");
		System.out.println(stack);
		System.out.println(stack.isEmpty());
		
		System.out.println(stack.peek());//to know who is at the peek in stack.
		
		stack.pop();//removes the element from the stack. Last in First Out.
		System.out.println(stack);
		stack.pop();
		stack.pop();
		System.out.println(stack.isEmpty());//true.
		//stack.pop();//EmptyStackException.
		//if the stack is empty and we try to pop(remove) the element we get "EmptyStackException".
		
	}
}
