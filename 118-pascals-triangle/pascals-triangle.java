class Solution {
    public List<List<Integer>> generate(int numRows) {
    List<List<Integer>> result = new ArrayList<>();
    List<Integer> ans = new ArrayList<>();
    ans.add(1);
    result.add(ans);

    List<Integer> previousRow = ans;

    for(int i=1;i<numRows;i++) {
    ans = new ArrayList<>();
    ans.add(1);
    for(int j = 1; j < previousRow.size(); j++) {
        ans.add(previousRow.get(j) + previousRow.get(j-1));
    }
    ans.add(1);
    result.add(ans);
    previousRow = ans;
}
return result;
    }
}