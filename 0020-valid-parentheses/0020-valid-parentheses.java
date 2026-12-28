class Solution {
    public boolean isValid(String s) {

Deque <Character> Stack = new ArrayDeque<>();
int y = s.length();

for(int i = 0 ; i<s.length();i++){
Character x = s.charAt(i);

if(x=='(' ||x=='[' ||x=='{' ){
    Stack.push(x);
}
else{ 
if(Stack.isEmpty())return false;
Character top = Stack.pop();

               if (x == ')' && top != '(') {
                    return false;
                }
                if (x == ']' && top != '[') {
                    return false;
                }
                if (x == '}' && top != '{') {
                    return false;
                }

}
}




        return Stack.isEmpty();


    }
}