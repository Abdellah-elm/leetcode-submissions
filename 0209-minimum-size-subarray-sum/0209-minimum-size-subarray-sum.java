class Solution {
    public int minSubArrayLen(int target, int[] nums) {

int l =0; int r=0; int min = 999999;
int s=0;
int  n = nums.length;
int k =0;
while(r<n ){
s += nums[r];
while(s>=target){
    min = Math.min(min ,r-l+1);
    s=s-nums[l];
    l++;
    k=1;

}
r++;

}
if (k==1){
    return min ;
}else{
    return 0;
}


    }
}