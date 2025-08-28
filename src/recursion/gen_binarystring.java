package recursion;

import java.util.Scanner;

public class gen_binarystring {
    public static void generate(String s,int n){
        int m=s.length();
        if(n==s.length()){
            System.out.println(s);
            return;
        }
        if(m==0 || s.charAt(m-1)=='0'){
            generate(s+"0",n);
            generate(s+"1",n);
        }else{
            generate(s+"0",n);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        generate("",n);
    }
}
