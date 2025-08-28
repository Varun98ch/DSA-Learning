package Stack;

import java.util.Stack;

public class Postfix_to_Infix {
    public static void main(String[] args) {
        String str="953+4*6/-";
        int n=str.length();
        Stack<String> val=new Stack<>();
        for(int i=0;i<n;i++){
            char ch=str.charAt(i);
            int ascii=(int) ch;
            if(ascii>=48 && ascii<=57){
                val.push(ch+"");
            }else{
                String v2=val.pop();
                String v1=val.pop();
                String t="("+v1+ch+v2+")";
                val.push(t);
            }
        }
        System.out.println(val.peek());
    }
}
