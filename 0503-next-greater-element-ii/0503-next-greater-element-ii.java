class Solution {
    public int[] nextGreaterElements(int[] nums) {
Stack<Integer> stack = new Stack <>();
int [] res = new int [nums.length];
Arrays.fill(res,-1);
int n = nums.length;
for(int i = 0 ; i< 2 *n ; i++ ){

int current= i % n ;

while(!stack.isEmpty() && nums[current]>nums[stack.peek()]){
int j = stack.pop();
res[j] = nums[current];

}




if(i<n){
    stack.push(i);
}
}

return res;



    }
}