package recursion;

import java.util.Scanner;

//Diagnol direction is also allowed to move
public class diagnalmaze {
    public static void Diagnalmaze(String p,int r,int c){
        if(r==1 && c==1){
            System.out.println(p);
            return ;
        }
        if(r>1 && c>1){
            Diagnalmaze(p+"(D_G)",r-1,c-1);
        }
        if(r>1){
            Diagnalmaze(p+"D",r-1,c);
        }
        if(c>1){
            Diagnalmaze(p+"R",r,c-1);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("m:");
        int m=sc.nextInt();
        System.out.println("n:");
        int n=sc.nextInt();
        Diagnalmaze( " ",m,n);
    }
}
