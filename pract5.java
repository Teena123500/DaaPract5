public class pract5 
{

    public static void findLCS(String str1, String str2) 
    {
        int m = str1.length();
        int n = str2.length();

        
        int[][] dp = new int[m + 1][n + 1];

        
        for (int i = 1; i <= m; i++) 
        {
            for (int j = 1; j <= n; j++) 
            {
                // If characters match, take the diagonal value and add 1
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) 
                {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } 
                else 
                {
                    // If they don't match, take the max of the top or left cell
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // The length of the LCS is in the bottom-right cell
        int lcsLength = dp[m][n];

        //Backtrack from the bottom-right corner to reconstruct the LCS string
        StringBuilder lcs = new StringBuilder();
        int i = m;
        int j = n;
        while (i > 0 && j > 0) 
        {
            // If characters at this position match, it's part of the LCS
            if (str1.charAt(i - 1) == str2.charAt(j - 1)) 
            {
                lcs.append(str1.charAt(i - 1));
                i--; // Move diagonally up-left
                j--;
            }
            // Otherwise, move in the direction of the larger value
            else if (dp[i - 1][j] > dp[i][j - 1]) 
            {
                i--; // Move up
            } else {
                j--; // Move left
            }
        }

        // The LCS is built in reverse, so reverse it to get the final string
        lcs.reverse();

        
        System.out.println("Final Cost (Length of LCS): " + lcsLength);
        System.out.println("Longest Common Subsequence (LCS): " + lcs.toString());
    }

    public static void main(String[] args) 
    {
        String x = "AGCCCTAAGGGCTACCTAGCTT";
        String y = "GACAGCCTACAAGCGTTAGCTTG";
        
        findLCS(x, y);
    }
}