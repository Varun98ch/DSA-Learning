package Stack;

import java.util.Stack;

public class Prefix_Evaluation {
    public static void main(String[] args) {
        Stack<Integer> val=new Stack<>();
        String str="-9/*+5346";
        int n=str.length();
        //we have to iterate in opposite direction in pefix alwalys
        for(int i=n-1;i>=0;i--){
            char ch=str.charAt(i);
            int ascii=(int) ch;
            if(ascii>=48 && ascii<=57){
                val.push(ascii-48);
            }else{
                //here we have to pop the v1 then v2 b/c of prefix
                int v1=val.pop();
                int v2=val.pop();
                if(ch=='+') val.push(v1+v2);
                if(ch=='-') val.push(v1-v2);
                if(ch=='*') val.push(v1*v2);
                if(ch=='/') val.push(v1/v2);
            }
        }
        System.out.println(val.peek());
    }
}
