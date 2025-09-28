public class pract5B 
{

    public static String findLrs(String text) 
    {
        int n = text.length();

        int[][] dp = new int[n + 1][n + 1];

       
        for (int i = 1; i <= n; i++) 
        {
            for (int j = 1; j <= n; j++) 
            {
                // If the characters match AND they are not at the same index
                if (text.charAt(i - 1) == text.charAt(j - 1) && i != j) 
                {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } 
                else 
                {
                    // Otherwise, take the best result from the previous cells
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        StringBuilder lrs = new StringBuilder();
        int i = n, j = n;
        while (i > 0 && j > 0) 
        {
            // If the current value in the table came from a diagonal match
            if (dp[i][j] == dp[i - 1][j - 1] + 1) 
            {
                lrs.append(text.charAt(i - 1));
                i--;
                j--;
            // If it came from the cell above
            } 
            else if (dp[i][j] == dp[i - 1][j]) 
            {
                i--;
            // If it came from the cell to the left
            } 
            else 
            {
                j--;
            }
        }

        return lrs.reverse().toString();
    }

    public static void main(String[] args) 
    {
        String myString = "AABCBDC";
        String lrsResult = findLrs(myString);

        System.out.println("String: " + myString);
        System.out.println("Longest Repeating Subsequence: " + lrsResult);
        System.out.println("Length: " + lrsResult.length());
    }
}