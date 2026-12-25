class Solution 
{
    public String mergeAlternately(String word1, String word2) 
    {
        StringBuilder x = new StringBuilder();

        int i = 0;

        while(i < word1.length() || i < word2.length())
        {
            if(i < word1.length())
                x.append(word1.charAt(i));

            if(i < word2.length())
                x.append(word2.charAt(i));

            i++;
        }

        return x.toString();
    }
}