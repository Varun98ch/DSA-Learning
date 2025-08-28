package recursion_playlist_kk.ArrayQues;

public class rotatedbinarysearch {
    public static void main(String[] args) {
        int[] arr={5,6,7,8,9,1,2,3};
//        int s=0;
//        int e=arr.length;
        int ans=RBS(arr,7,0,arr.length);
        System.out.println(ans);
    }
    static int RBS(int[] arr,int target,int s,int e){
        if(s>e){
            return -1;
        }
        int mid=s+(e-s)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(arr[s]<=arr[mid]){
            //check for left half that it is sorted or not upper condition
            //this done for if the array is sorted
            if(target>=arr[s] && target<=arr[mid]){
                return RBS(arr,target,s,mid-1);  //elemenate left half
            }
            else{
                return RBS(arr,target,mid+1,e);  //if target is not in that sorted area so s=mid+1 go in second half
            }
        }
        if(target>=arr[mid] && target<=arr[e]){
            return RBS(arr,target,mid+1 ,e);
        }
        else{
            return RBS(arr,target,s,mid-1);
        }

    }
}
