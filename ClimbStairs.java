class ClimbStairs {
    public int climbStairs(int n)
    {
        int prev = 1;
        int current = 2;
        int i = 2;
        do
        {
            if(n == 1 || n == 2)
            {
                return n;
            }
            else
            {
                int temp = prev;
                prev = current;
                current += temp;
            }
            i++;
        }
        while(i < n);
        return current;
    }
}