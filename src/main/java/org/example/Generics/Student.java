package org.example.Generics;


//Comparable example
public class Student implements Comparable<Student> {
     int roll;
     float marks;
     public Student(int no,float m){
         roll=no;
         marks=m;
     }

    @Override
    public String toString() {
        return "Student{" +
                "marks=" + marks +
                '}';
    }

    @Override
    public int compareTo(Student o) {
        return (int)(this.marks-o.marks);
    }
}
