package org.example.Stack;

import org.example.Queue.CustomQueue;

public class CustomMain {
    public static void main(String[] args) {
        DynamicCustomStack stack=new DynamicCustomStack();
        stack.insert(3);
        stack.insert(4);
        stack.insert(5);
        stack.insert(6);
        stack.insert(7);
        System.out.println(stack.size());
        stack.display();
        System.out.println("");
        stack.remove();
        stack.insert(8);
        stack.insert(9);
        stack.display();
        System.out.println("");
        System.out.println(stack.size());
    }
}
