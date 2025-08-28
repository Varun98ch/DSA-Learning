package recursion;

import java.util.ArrayList;
import java.util.Scanner;

public class printmazepath {
    public static void printmaze( String p,int r,int c){
        if(r==1 && c==1){
            System.out.println(p);
            return ;
        }
        if(r>1){
            printmaze(p+"D",r-1,c);
        }
        if(c>1){
            printmaze(p+"R",r,c-1);
        }
    }
    static ArrayList<String> printmaze1(String p, int r, int c){
        if(r==1 && c==1){
            ArrayList<String> ans=new ArrayList<>();
            ans.add(p);
            return ans;
        }
        ArrayList<String> res=new ArrayList<>();
        if(r>1){
            res.addAll(printmaze1(p+'D',r-1,c));
        }
        if(c>1){
            res.addAll(printmaze1(p+'R',r,c-1));
        }
        return res;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("m:");
        int m=sc.nextInt();
        System.out.println("n:");
        int n=sc.nextInt();
        printmaze( " ",m,n);
        System.out.println(printmaze1("",m,n));
    }
}
