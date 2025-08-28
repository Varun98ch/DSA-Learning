package Searching.interview_question;

public class smallestletterinarray {
    public static void main(String[] args) {
        char[] arr={'v','d','k','l'};
        char var='e';
        char ans=letter(arr,var);
        System.out.println(ans);
    }
    static char letter(char[] arr,char target) {
        int start = 0;
        int end = arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target<arr[mid]){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
    return arr[start % arr.length];             //we are return that what is at that index
    }
}
//letters wrap around
