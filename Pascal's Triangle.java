class Solution {
    public List<List<Integer>> generate(int numRows)
    {
        List<List<Integer>> results = new ArrayList<>();
        List<Integer> prev = new ArrayList<>();
        prev.add(1);
        results.add(prev);
        if(numRows == 1)
            return results;
        List<Integer> current = new ArrayList<>();
        current.add(1);        current.add(1);
        results.add(current);
        if(numRows == 2)
            return results;
        
        int count = 2;
        while(count < numRows)
        {
            prev = current;
            current = new ArrayList<>();
            current.add(1);
            for(int i = 1; i < prev.size(); i++)
            {
                current.add(prev.get(i - 1) + prev.get(i));
            }
            current.add(1);
            results.add(current);
            count++;
        }
        return results;
    }
}