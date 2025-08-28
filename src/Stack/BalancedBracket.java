package Stack;

import java.util.*;
import java.util.Stack;

public class BalancedBracket {
    public static boolean balanced(String str){
        Stack<Character> st=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='('){
                st.push(ch);
            }else{
                if(st.size()==0){
                    return false;
                }
                if(st.peek()=='(') st.pop();
            }
        }
        if(st.size()>0) return false;
        return true;
    }
    public static int removal(String str){
        Stack<Character> st=new Stack<>();
        int open=0;
        int removal=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch=='('){
                open++;
            }else if(ch==')'){
                if(open>0){
                    open--;
                }else{
                    removal++;
                }
            }
        }
        return open +removal;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.println(removal(str));
        //System.out.println(balanced(str));
    }
}
