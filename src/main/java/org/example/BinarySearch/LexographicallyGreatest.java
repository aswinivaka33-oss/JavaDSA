package org.example.BinarySearch;

public class LexographicallyGreatest {
    public static void main(String[] args){
        char[] arr = {'c','f','j'};
        char target = 'c';
        char res = nextGreatestLetter(arr, target);
        System.out.println(res);
    }
    public static char nextGreatestLetter(char[] letters, char target) {
        int s=0;
        int e=letters.length-1;
        while(s<=e){
            if (target=='z' || ((int)target>=(int)letters[e])){
                return letters[s];
            }
            int m=s+(e-s)/2;
            if ((int)letters[m]<=(int)target){
                s=m+1;
            } else if((int)letters[m]>(int)target && ((int)letters[m-1]>(int)target)){
                e=m-1;
            } else {
                return letters[m];
            }
        }
        return letters[s];
    }
}
