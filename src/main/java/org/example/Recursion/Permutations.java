package org.example.Recursion;

import java.util.*;

public class Permutations {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<>();
        al.addAll(allPermutations("","abcd"));
        Collections.sort(al);
        int h=Integer.valueOf('%');
        System.out.println('a'+25);
        //ArrayList<String> al=allPermutations("","abc");
        List<Integer> l=new ArrayList<>();
        l.add(10);l.add(20);l.add(30);
        System.out.println(keyPad("","78"));
        System.out.println(permutations(new ArrayList<>(),l));
        //System.out.println(al);
    }

    static String permutationsOfString(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return p;
        }
        char ch = up.charAt(0);
        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i);
            permutationsOfString(f + ch + s, up.substring(1));
        }
        return p;
    }

    static ArrayList<String> permutations(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> al = new ArrayList<>();
            al.add(p);
            return al;
        }
        char ch = up.charAt(0);
        ArrayList<String> aList = new ArrayList<>();
        for (int i = 0; i <= p.length(); i++) {
            String f = p.substring(0, i);
            String s = p.substring(i);
            aList.addAll(permutations(f + ch + s, up.substring(1)));
        }
        return aList;
    }
    public static ArrayList<String> allPermutations(String p, String up){
        if (up.isEmpty()){
            ArrayList<String> al = new ArrayList<>();
            al.add(p);
            return al;
        }
        ArrayList al=new ArrayList<>();
        char ch=up.charAt(0);
        for (int i=0;i<=p.length();i++){
            String f=p.substring(0,i);
            String s=p.substring(i);
            al.addAll(allPermutations(f+ch+s,up.substring(1)));
        }
        return al;
    }

    static List<List<Integer>> permutations(List<Integer> p, List<Integer> up) {
        if (up.isEmpty()) {
            List<List<Integer>> h = new ArrayList<>();
            h.add(p);
            return h;
        }
        int k = up.get(0);
        List<List<Integer>> aList = new ArrayList<>();
        for (int i = 0; i <= p.size(); i++) {
            List<Integer> f = new ArrayList<>(p.subList(0, i));
            List<Integer> s = new ArrayList<>(p.subList(i, p.size()));
            f.add(k);
            f.addAll(s);
            aList.addAll(permutations(f, up.subList(1, up.size())));
        }
        return aList;
    }

    static List<String> keyPad(String p, String up) {
        if (up.isEmpty()) {
            List<String> ll = new ArrayList<>();
            ll.add(p);
            return ll;
        }
        List<String> al = new ArrayList<>();
        int digit = up.charAt(0) - '0';
        for (int i = (digit - 1) * 3; i < digit * 3; i++) {
            char c = (char) ('a' + i);
            al.addAll(keyPad(p + c, up.substring(1)));
        }
        return al;
    }

    static List<String> sumDie(String p, String up) {
        if (up.isEmpty()) {
            List<String> ll = new ArrayList<>();
            ll.add(p);
            return ll;
        }
        List<String> al = new ArrayList<>();
        int digit = up.charAt(0) - '0';
        for (int i = (digit - 1) * 3; i < digit * 3; i++) {
            char c = (char) ('a' + i);
            al.addAll(keyPad(p + c, up.substring(1)));
        }
        return al;
    }
}
