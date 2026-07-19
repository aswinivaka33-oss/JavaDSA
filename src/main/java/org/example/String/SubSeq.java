package org.example.String;

import java.util.ArrayList;

public class SubSeq {
    public static void main(String[] args) {
        subSeqAscii("","abc");
        System.out.println(subSeq1("","abc"));
    }
    static void subSeq(String p,String up){
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        subSeq(p+ch,up.substring(1));
        subSeq(p,up.substring(1));
    }
    static void subSeqAscii(String p,String up){
        if (up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch=up.charAt(0);
        subSeqAscii(p+ch,up.substring(1));
        subSeqAscii(p,up.substring(1));
        subSeqAscii(p+(ch+0),up.substring(1));
    }
    static ArrayList<String> subSeq1(String p, String up){
        ArrayList<String> al = new ArrayList<>();
        if (up.isEmpty()){
            if (p.isEmpty()){
                return al;
            } else {
                al.add(p);
                return al;
            }
        }
        char ch=up.charAt(0);
        al.addAll(subSeq1(p+ch,up.substring(1)));
        al.addAll(subSeq1(p,up.substring(1)));
        return al;
    }
}
