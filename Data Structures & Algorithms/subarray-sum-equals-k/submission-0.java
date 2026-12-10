class Solution {
    public int subarraySum(int[] nums, int k) {

        int n=nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        int pre=0;
        int count=0;
       // map.put(0,1); ya to ye krdu mai
        
        
        for(int i=0;i<n;i++){
            pre+=nums[i];
            
            int comp=pre-k;
            if(pre==k)count++;//ya ye krdu

            if(map.containsKey(comp)){
                count+=map.get(comp);
            }
            map.put(pre,map.getOrDefault(pre,0)+1);

        }
        return count;
    }
}