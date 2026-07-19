package org.example.Queue;

import java.util.Stack;

public class QueueByStacks {
    Stack<Integer> stack1 = new Stack<>();
    Stack<Integer> stack2 = new Stack<>();
    public QueueByStacks() {
        this.stack1=new Stack<>();
    }
    public void push(int num){
        stack1.push(num);
    }
    public int pop(){
        while(!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        int removedElement=stack2.pop();
        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
        return removedElement;
    }
    public int peek(){
        while(!stack1.isEmpty()){
            stack2.push(stack1.pop());
        }
        int peekEle=stack2.peek();
        while(!stack2.isEmpty()){
            stack1.push(stack2.pop());
        }
        return peekEle;
    }
    public boolean empty(){
        return stack1.isEmpty();
    }
}
