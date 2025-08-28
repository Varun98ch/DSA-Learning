package Searching.interview_question;
//nos first increase and then decrease like mountains
//it is also called bitonic array
//Ques. - find the peak in array
//the elements are not repeated
//it is also a type of sorted array which is first sorted in inc. order than sorted on dec. order
public class peakindxmountain {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,6,3,1,0};
        int ans=peak(arr);
        System.out.println(ans);
    }
    static int peak(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                //you are in dec part in arr
                //this may be the ans ,but look at left
                //this is why end != mid-1
                end=mid;
            }else{
                //you are in asc part of the arr
                start=mid+1;//because we know that mid+1 element >  mid element
            }
        }
        //in the end start == end and pointing to the largest no because of the 2 checks above
        //start and end are always trying to find max elements in the above 2 check
        //hence,when they are just pointing to just one element,that is the max one because that is what the checks say
        //more elaboration:at every point of time for start and end they have the best possible ans till that time
        //and if we are saying that only one item is remaining, hence because of above line that is best possible ans
        return arr[start]; //u can return both as start and end both are equal
        //return start it will give u index value
    }
}
