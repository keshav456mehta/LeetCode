
class Solution 
{
    public String removeDuplicates(String s) 
    {
        StringBuilder st = new StringBuilder();

        for(int i = 0; i < s.length(); i++)
        {
            char ch = s.charAt(i);

            if(st.length() > 0 && st.charAt(st.length() - 1) == ch)
            {
                st.deleteCharAt(st.length() - 1);
            }
            else
            {
                st.append(ch);
            }
        }

        return st.toString();
    }
}

// class Solution 
// {
//     public String removeDuplicates(String s) 
//     {
//         Stack<Character> ss = new Stack<Character>();

//         for(int i = 0; i < s.length(); i++)
//         {
//             if(!ss.isEmpty() && s.charAt(i) == ss.peek())
//             {
//                 ss.pop();
//             }
//             else
//             {
//                 ss.push(s.charAt(i));
//             }
//         }

//         String ans = "";

//         while(!ss.isEmpty())
//         {
//             ans = ss.pop() + ans;
//         }

//         return ans;
//     }
// }
