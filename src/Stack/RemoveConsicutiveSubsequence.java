package Stack;

import java.util.Stack;

public class RemoveConsicutiveSubsequence {
    public static int[] remove(int[] arr){
        Stack<Integer> st=new Stack<>();
        int n=arr.length;
        for(int i=0;i<arr.length;i++){
            if(st.size()==0 || st.peek()!=arr[i]) st.push(arr[i]);
            else if(arr[i]==st.peek()){
                if(i==n-1 || arr[i]!=arr[i+1]){
                    st.pop();
                }
            }
        }
        int[] res=new int[st.size()];
        int h=res.length;
        for(int i=h-1;i>=0;i--){ 
            int s=st.pop();
            res[i]=s;
        }
        return res;
    }
    public static void main(String[] args) {
        int[] arr={1,2,2,3,10,10,10,4,4,4,5,7,7,2};
        int[] res=remove(arr);
        for(int i=0;i<res.length;i++){
            System.out.print(res[i]+" ");
        }
    }
}
