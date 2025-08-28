package conditional_loops.src;

import java.util.Scanner;

public class alphabetcheck {
    public static void main(String[] args) {
        Scanner var=new Scanner(System.in);
        char ch= var.next().trim().charAt(0);
        if(ch>='a' && ch<='z'){
            System.out.println("it is in lower case");
        }
        else{
            System.out.println("it is in upper case");
        }
    }
}
