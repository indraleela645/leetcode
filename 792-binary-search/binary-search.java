class Solution {
    public int search(int[] nums, int target) {
        return bs(nums,target,0,nums.length-1);
    }

    int bs(int a[],int tar,int st,int ed){
        if(st>ed)
          return -1;
        int mid=st+(ed-st)/2;
        if(a[mid]==tar)
            return mid;
        if(a[mid]>tar)
            return bs(a,tar,st,mid-1);
        else
            return bs(a,tar,mid+1,ed); 
    }
        // while(l<=r)
        // {
        //    int mid=(l+r)/2;
        //     if(nums[mid]==target)
        //     {
        //         return mid;
        //     }
        //     else if(nums[mid]<target)
        //     {
        //         l=mid+1;
        //     }
        //     else
        //     {
        //         r=mid-1;
        //     }
        // }
        // return -1;
    
}