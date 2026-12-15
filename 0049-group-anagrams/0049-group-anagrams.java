class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
 
 HashMap <String,List<String>> map = new HashMap<>();

 for(String S : strs){
char[] e = S.toCharArray();
Arrays.sort(e);
String key = new String(e);

if(!map.containsKey(key)){

    map.put(key, new ArrayList<>());
}
map.get(key).add(S);



 }
 return new ArrayList<>(map.values());
 
 
 
    }
}