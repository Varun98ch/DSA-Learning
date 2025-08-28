package recursion;

import java.util.Scanner;

public class maze_path {
    public static int maze1(int r,int c,int m ,int n){
        if(r==m || c==n) return 1;
        int right=maze1(r,c+1,m,n);
        int down=maze1(r+1,c,m,n);
        return right+down;
    }
    public static int maze2(int r,int c){
        if(r==1 || c==1) return 1;
        int right=maze2(r,c-1);
        int down=maze2(r-1,c);
        return right+down;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("m:");
        int m=sc.nextInt();
        System.out.println("n:");
        int n=sc.nextInt();
        System.out.println(maze1(1,1,m,n));
        System.out.println(maze2(m,n));
    }

}
