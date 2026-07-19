package Day4;

import java.util.Arrays;

public class SWTargetSum {
    public static int[] TargetSum(int []arr,int k,int target){
        int ws=0;
        for(int i=0;i<k;i++){
            ws+=arr[i];
        }
        if(ws==target)return new int[]{0,k-1};
        for(int i=k;i<arr.length;i++){
            ws+=arr[i]-arr[i-k];
            if(ws==target)return new int[]{i-k+1,i};
        }
        return  new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int []arr={2,5,4,3,6,7,9,8};
        int k=3;//Window Size
        int target=22;
        int [] result=TargetSum(arr,k,target);
        //System.out.println(result);
        System.out.println(Arrays.toString(result));

    }
}
