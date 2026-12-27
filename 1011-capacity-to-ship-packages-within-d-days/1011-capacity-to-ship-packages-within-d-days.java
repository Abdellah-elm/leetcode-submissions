class Solution {
    public int shipWithinDays(int[] weights, int days) {

int l =0;
int r =0;
for(int p : weights){
r+=p;
l=Math.max(l,p);
}


while(l<r){
  
    int jours = 1;
int load = 0;
int mid = l +(r-l)/2;
for (int w : weights) {
if (load + w > mid) {
    jours++;
    load = w;
} else {
    load += w;
}
}
if(jours<= days){
    r=mid;
}else{
    l=mid+1;
}




}
return l;





    }
}