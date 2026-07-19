package org.example.String;

import java.util.HashMap;
import java.util.Map;

public class Pangram {
    public static void main(String[] args) {
        System.out.println(checkIfPangram("thequickbrownfoxjumpsoverthelazydog"));
    }
    public static boolean checkIfPangram(String sentence) {
        Map<Character,Integer> hm=new HashMap<>();
        for (int i=0;i<26;i++){
            Character ch=(char)('a'+i);
            hm.put(ch,0);
        }
        for (int i=0;i<sentence.length();i++){
            int count=hm.get(sentence.charAt(i));
            hm.put(sentence.charAt(i),count+1);
        }
        if (hm.containsValue(0)){
            return false;
        }
        return true;
    }
}
