

class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> duplicate = new HashSet<>();
        for ( int d : nums){
            if(! duplicate.add(d)){
                return true;
            }
        }
        return false;
    }
}