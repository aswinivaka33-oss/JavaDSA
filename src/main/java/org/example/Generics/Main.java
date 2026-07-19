package org.example.Generics;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(12, 76.9f);
        Student s2 = new Student(14, 80.9f);
        Student s3 = new Student(15, 72.9f);
        Student s4 = new Student(16, 96.9f);


        Student[] students = {s1,s2,s3,s4};
        Arrays.sort(students);

        System.out.println(Arrays.toString(students));
        if (s1.compareTo(s2)<0){
            System.out.println("s2 has highest score");
            System.out.println(s1.compareTo(s2));
        }
    }
}
