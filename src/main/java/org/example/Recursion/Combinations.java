package org.example.Recursion;

import java.util.ArrayList;
import java.util.List;

public class Combinations {
    public static void main(String[] args) {
        System.out.println(dice(new ArrayList<>(),3));
        dice("",3);
    }
    static List<List<Integer>> dice(List<Integer> p,int up){
        if (up==0) {
            List<List<Integer>> al=new ArrayList<>();
            al.add(p);
            return al;
        }
        List<List<Integer>> alo=new ArrayList<>();
        for (int i=1;i<=6;i++){
            if (up>=i){
                List<Integer> next= new ArrayList<>(p);
                next.add(i);
                alo.addAll(dice(next,up-i));
            }
        }
        return alo;
    }
    static void dice(String p,int up){
        if (up==0) {
            System.out.println(p);
            return;
        }
        for (int i=1;i<=6;i++){
            if (up>=i){
                dice(p+i,up-i);
            }
        }
    }
}
