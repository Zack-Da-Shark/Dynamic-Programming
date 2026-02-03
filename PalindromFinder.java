import java.util.HashMap;

class Solution
{
    public String longestPalindrome(String s)
    {
        if(s.length() == 1)
            return s.substring(0, 1);
        //There was a better way all this time...
        int[][] donut = new int[s.length()][s.length()];
        String longest = "";
        for(int length = 1; length <= s.length(); length++)
        {
            for(int i = 0; i < s.length(); i++)
            {
                int j = i + length - 1;
                if(j >= s.length())
                    break;
                
                //Now have i and j
                //Save the palindrome's length
                if(s.charAt(i) == s.charAt(j))
                {
                    if(length == 1 || length == 2)
                    {
                        donut[i][j] = length;
                    }
                    else
                    {
                        //longer strings, check inner characters first
                        if(donut[i + 1][j - 1] != 0)
                            donut[i][j] = length;
                        else
                            donut[i][j] = 0;
                    }
                }
                else
                    donut[i][j] = 0;
                //Here, we check the substrings now
                if(longest.length() < donut[i][j])
                    longest = s.substring(i, j + 1);
            }
        }
        return longest;
    }
}