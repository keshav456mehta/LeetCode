
class Solution 
{
    public String removeDuplicates(String s) 
    {
        Stack<Character> ss = new Stack<Character>();

        for(int i = 0; i < s.length(); i++)
        {
            if(!ss.isEmpty() && s.charAt(i) == ss.peek())
            {
                ss.pop();
            }
            else
            {
                ss.push(s.charAt(i));
            }
        }

        String ans = "";

        while(!ss.isEmpty())
        {
            ans = ss.pop() + ans;
        }

        return ans;
    }
}
