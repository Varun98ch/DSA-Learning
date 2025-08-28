package Stack;
import java.util.*;
public class copystack {
    public static void main(String[] args){
        Stack<Integer> st=new Stack<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no of element");
        int n=sc.nextInt();
        System.out.println("enter elements:");
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            st.push(x);
        }
        Stack<Integer> gt=new Stack<>();
        while(st.size()>0){
            int h=st.peek();
            gt.push(h);
            st.pop();
        }
//        System.out.println(gt);
        Stack<Integer> rt=new Stack<>();
        while(gt.size()>0){
            int i=gt.peek();
            rt.push(i);
            gt.pop();
        }
        System.out.println(rt);
    }
}
