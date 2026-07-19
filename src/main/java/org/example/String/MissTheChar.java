package org.example.String;

public class MissTheChar {
    public static void main(String[] args) {
        System.out.println(missTheChar("bccaadajkil",0));
        System.out.println(skipTheChar("bccaadajkil"));
        System.out.println(skipTheWord("bccaadajkil","jkil"));
        char ch='a'+1;
        System.out.println(ch);
        skip("bccaadajkil","");
    }
    static String missTheChar(String s, int i){
        String l;
        if (i==s.length()){
            return "";
        }
        if (s.charAt(i)=='a'){
            l=missTheChar(s,i+1);
        } else {
            l = s.charAt(i) + missTheChar(s, i + 1);
        }
        return l;
    }
    static String skipTheChar(String s){
        String l;
        if (s.isEmpty()){
            return "";
        }
        char ch = s.charAt(0);
        if (ch=='a'){
            l=skipTheChar(s.substring(1));
        } else {
            l=ch+skipTheChar(s.substring(1));
        }
        return l;
    }
    static void skip(String s, String o){
        if (s.isEmpty()){
            System.out.println(o);
            return;
        }
        char ch = s.charAt(0);
        if (ch=='a'){
            skip(s.substring(1),o);
        } else {
            skip(s.substring(1),o+ch);
        }
    }
    static String skipTheWord(String s, String o){
        String l;
        if (s.isEmpty()){
            return "";
        }
        char c=s.charAt(0);
        if (s.startsWith(o)){
            l=skipTheWord(s.substring(o.length()),o);
        } else {
            l=c+skipTheWord(s.substring(1),o);
        }
        return l;
    }
}
