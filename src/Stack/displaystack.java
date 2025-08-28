package Stack;

import java.util.Stack;

public class displaystack {
    public static void displayRecursion(Stack<Integer> st){
        if(st.size()==0) return ;
        int top=st.pop();
        System.out.print(top+" ");
        displayRecursion(st);
        st.push(top);

    }
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(4);
        st.push(5);
        st.push(7);
        st.push(3);
        st.push(9);
        displayRecursion(st);

        //System.out.println(st);
        //System.out.println(st);
//        Stack<Integer> rt=new Stack<>();
//        while(st.size()>0){
//            rt.push(st.pop());
//        }
//        while(rt.size()>0){
//            int x=rt.pop();
//            System.out.println(x);
//            st.push(x);
//        }
        //System.out.println(st);
//        int n=st.size();
//        int[] arr=new int[n];
//        for(int i=n-1;i>=0;i--){
//            int x=st.peek();
//            arr[i]=x;
//            st.pop();
//        }
//        for(int i=0;i<n;i++){
//            System.out.print(arr[i]+"  ");
//        }
    }
}
