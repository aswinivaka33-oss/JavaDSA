package org.demo;

import java.util.ArrayList;
import java.util.List;

public class demo {
    public static void main(String[] args) {
        int n=3;
        List<String> al=processBalancedStrings("[[[","",0,n);
        System.out.println(al);
    }
    public static List<String> processBalancedStrings(String p, String up, int k, int n){
        if (k==n || p.isEmpty()) {
            int z = up.length();
            for (int i = 0; i < z; i++) {
                up = up + "]";
            }
            return List.of(up);
        }
        List<String> stringList=new ArrayList<>();
        stringList.addAll(processBalancedStrings(p.substring(k+1),up+p.substring(0,k+1),k+1,n));
        return stringList;
    }
}
