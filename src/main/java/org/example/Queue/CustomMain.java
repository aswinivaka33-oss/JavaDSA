package org.example.Queue;

public class CustomMain {
    public static void main(String[] args) {
        DynamicCustomQueue queue = new DynamicCustomQueue();
        queue.insert(2);
        queue.insert(3);
        queue.insert(4);
        queue.insert(5);
        queue.insert(6);
        System.out.println(queue.size());
        queue.insert(7);
        queue.display();
        queue.remove();
        System.out.println("");
        queue.display();
    }
}
