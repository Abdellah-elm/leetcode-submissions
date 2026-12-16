class Solution {
    public int[] productExceptSelf(int[] nums) {
       
int[] res = new int[nums.length];
int[] res1 = new int[nums.length];
int[] res3 = new int[nums.length];

int j =1;
int p = 1;
int n = nums.length-1;
for (int i = 0; i < nums.length; i++) {

    res[i] =p;
    p = p*nums[i];

    res1[n-i]=j;
    j=j*nums[n-i];



}
for (int i = 0; i < nums.length; i++) {
res3[i]=res[i]*res1[i];
}

return res3;
    }
}