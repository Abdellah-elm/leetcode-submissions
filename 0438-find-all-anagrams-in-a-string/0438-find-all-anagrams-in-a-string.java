class Solution {
    public List<Integer> findAnagrams(String s, String p) {

int [] count = new int[26];
       List<Integer> res = new ArrayList<>();
int [] count2 = new int[26];

int n = s.length();
int m = p.length();

if (n < m) return res;
for(int i = 0 ; i<m;i++){
count[p.charAt(i)-'a']++;
count2[s.charAt(i)-'a']++;

}
if (Arrays.equals(count, count2))res.add(0);
 
for(int r=m ;r<n;r++){

count2[s.charAt(r)-'a']++;

count2[s.charAt(r-m)-'a']--;

    if (Arrays.equals(count, count2)) res.add(r-m+1);
}


return res ;
    }
}