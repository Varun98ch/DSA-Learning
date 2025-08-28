package Searching.linear;

public class sumrow {
    public static void main(String[] args) {
        int[][] arr={
                {1,2,3,4},
                {5,6,7},
                {9,2,3}
        };
        int ans=rowsum(arr);
        System.out.println(ans);

    }
    static int rowsum(int[][] arr){
        int maxvl=0;
        for(int row=0;row<arr.length;row++){
            int sum=0;
            for(int col=0;col<arr[row].length;col++){
                sum=sum+arr[row][col];
            }
            if(sum>maxvl){
                maxvl=sum;
            }
        }
        return maxvl;
    }
}
