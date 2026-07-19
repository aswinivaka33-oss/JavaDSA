package org.example.hh;

import java.util.*;

public class test {
    public static class MyComparator implements Comparator<Integer> {

        @Override
        public int compare(Integer o1, Integer o2) {
            return o2-o1;
        }
    }
    public static void main(String[] args) {
        int total=20;
        for (int i=1;i<total;i++){
            int y=20-3*i;
            int z=2*i;
            if (y>0 && z>0 && z<total){
                System.out.println("x: "+i+" y: "+y+" z: "+z);
            }
        }
        Map<Employee, Integer> hm=new HashMap<>();
        hm.put(new Employee(1,"Aswini"),1200);
        hm.put(new Employee(2,"Reddy"),1300);
        List<Integer> ls=new ArrayList<>();
        ls.add(9);
        ls.add(10);
        ls.add(8);
        ls.sort(new MyComparator());
        System.out.println(ls);
        System.out.println(hm);
    }
}
