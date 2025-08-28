package Stack;

import java.util.Stack;

public class LargestRectsngleinHistogram {
    public static void main(String[] args) {
        int[] arr={5,2,4,6,3,5};
        int n=arr.length;
        Stack<Integer> st=new Stack<>();
        int[] nse=new int[n];
        int[] pse=new int[n];
        // calculate next smaller element
        st.push(n-1);
        nse[n-1]=n;
        for(int i=n-2;i>=0;i--){
            while(st.size()>0 && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            if(st.size()==0) nse[i]=n;
            else nse[i]=st.peek();
            st.push(i);
        }
        //empty stack to use it againg
        while(st.size()>0) st.pop();
        //calculate previous smaller element
        st.push(0);
        pse[0]=-1;
        for(int i=1;i<n;i++){
            while( st.size()>0 && arr[st.peek()]>=arr[i]){
                st.pop();
            }
            if(st.size()==0) pse[i]=-1;
            else pse[i]=st.peek();
            st.push(i);
        }
        int max=-1;
        for(int i=0;i<n;i++){
            int area=arr[i]*(nse[i]-pse[i]-1);
            max=Math.max(max,area);
        }
        System.out.println(max);
    }
}
