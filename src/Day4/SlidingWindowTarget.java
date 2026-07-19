package Day4;
public class SlidingWindowTarget {
    public static boolean TargetSum(int []arr,int k,int target){
       int ws=0;
       for(int i=0;i<k;i++){
           ws+=arr[i];
       }
       if(ws==target)return true;
       for(int i=k;i<arr.length;i++){
           ws+=arr[i]-arr[i-k];
           if(ws==target)return true;
       }
       return false;
    }
    public static void main(String[] args) {
        int []arr={2,5,4,3,6,7,9,8};
        int k=3;//Window Size
        int target=22;
        boolean result=TargetSum(arr,k,target);
        if(result){
            System.out.println("Target Sum found");
        }
        else{
            System.out.println("Not found");
        }
    }
}
