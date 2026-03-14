package org.example.Maths;

public class Sqrt {
    public static void main(String[] args) {
        int n=40;
        int p=3;
        System.out.println(sqrt(n,p));
    }
    static double sqrt(int n, int p){
        int s=1,e=n;int m=s + (e-s)/2;double root=0.0;
        while(s<=e){
            m=s + (e-s)/2;
            if (m*m==n){
                return m;
            } else if (m*m>n){
                e=m-1;
            } else {
                s=m+1;
            }
        }
        root+=m;
        double k=0.1;
        while(p>0){
            while (root*root<=n){
                root+=k;
            }
            root-=k;
            k/=10;
            p--;
        }
        return root;
    }
}
