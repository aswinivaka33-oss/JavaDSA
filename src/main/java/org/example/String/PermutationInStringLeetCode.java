package org.example.String;

import java.util.ArrayList;
import java.util.List;

public class PermutationInStringLeetCode {
    public static void main(String[] args) {
        System.out.println(checkInclusion("ab", "eidbaooo"));
    }
    public static boolean checkInclusion(String s1, String s2) {
        List<String> s1P=permutationsString("",s1);
        List<String> s2P=subSeq("",s2);
        System.out.println(s1P);
        System.out.println(s2P);
        boolean k=false;
        for (String s:s1P){
            if(s2P.contains(s)){
                k=true;
                break;
            }
        }
        return k;
    }
    static List<String> permutationsString(String p, String up){
        if (up.isEmpty()){
            List<String> ls=new ArrayList<>();
            ls.add(p);
            return ls;
        }
        List<String> aList=new ArrayList<>();
        char ch=up.charAt(0);
        for (int i=0;i<=p.length();i++){
            String f=p.substring(0,i);
            String s=p.substring(i);
            aList.addAll(permutationsString(f+ch+s,up.substring(1)));
        }
        return aList;
    }
    static List<String> subSeq(String p,String up){
        if (up.isEmpty()){
            List<String> al=new ArrayList<>();
            al.add(p);
            return al;
        }
        char ch=up.charAt(0);List<String> al=new ArrayList<>();
        al.addAll(subSeq(p+ch,up.substring(1)));
        al.addAll(subSeq(p,up.substring(1)));
        return al;
    }
}
