package org.example.BitManipulation;

import java.util.ArrayList;
import java.util.Collections;

public class BitManipulation {
    public static void main(String[] args) {
 //       bitManipulation(70,3);
        System.out.println(bitsAtPlaces(8));
    //    bitManipulation(70,3);
        System.out.println(minBitFlips(10,7));
    }
    static void bitManipulation(int num, int i) {
        // code here
        System.out.print(num & (1<<i-1));
        int s=num+(int)Math.pow(2,i);
        if ((num & (1<<i-1))==0) {
            System.out.print(s);
        } else {
            System.out.print(num);
        }
        s=num-(int)Math.pow(2,i);
        if ((num & (1<<i-1))==0){
            System.out.print(num);
        } else {
            System.out.print(s);
        }
    }
    static ArrayList<Integer> bitsAtPlaces(int n){
        int i=0;
        ArrayList<Integer> al = new ArrayList<>();
        if(n<=0){
            return al;
        }
        if (n==1){
            al.add(1);
            al.add(1);
            return al;
        }
        if (n==2){
            al.add(2);
            al.add(1);
            return al;
        }
        int c=(int)Math.pow(2,i);
        while(n>c){
            if ((n&c)==c){
                al.add(i);
            }
            i++;
            c=(int)Math.pow(2,i);
        }
        int k=al.size();
        if (k==1){
            al.add(0,1);
            return al;
        }
        int l=al.get(k-1)+1;
        for (int j=0;j<k;j++){
            al.add(j,l-al.get(j));
            al.remove(j+1);
        }
        Collections.reverse(al);
        al.add(0,al.size());
        return al;
    }
    public static int minBitFlips(int start, int goal) {
        int j=0;
        int i=(int)Math.pow(2,j);int count=0;
        while(start!=goal){
            if ((goal&i)==i && (start&i)!=i){
                start+=i;count++;
            } else if ((goal&i)==0 && (start&i)!=0){
                start-=i;count++;
            }
            j++;
            i=(int)Math.pow(2,j);
        }
        return count;
    }
}
