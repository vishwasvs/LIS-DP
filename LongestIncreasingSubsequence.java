// public class LongestIncreasingSubsequence {
//     public static void main(String[] args) {
//         int[] arr = {5,4,11,1,6};

//         int res = sub(0,-1,arr);
//         System.out.println(res);
//     }

//     public static int sub(int ind,int prev,int[] arr)   
//     {
//         if(ind == arr.length) return 0;


//         int nottake = sub(ind+1,prev,arr); 

//         int take = 0;
//         if(prev==-1 || arr[ind]>arr[prev])
//              take = 1+sub(ind+1,ind,arr);

//         return Math.max(nottake, take);
//     }
   
// }

import java.util.Arrays;

public class LongestIncreasingSubsequence {
    public static void main(String[] args) {
        int[] arr = {5,4,11,1,16,8};

        int res = sub(arr);
        System.out.println(res);
    }

    public static int sub(int[] arr)   
    {
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp,1);

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<i-1;j++)
            {
                if(arr[i]>arr[j])
                    dp[i] = Math.max(dp[i],1+dp[j]);
            }
        }
        int maxi = 0;
        for(int i=0;i<n;i++)
        {
            maxi = Math.max(maxi,dp[i]);
        }
        return maxi;
    }
   
}
