class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        HashSet<Integer> hs=new HashSet<>();
        for(int x:nums){
            hs.add(x);
        }
        for(int x:hs){
            int num=reverse(x);
            if(!hs.contains(num)){
                return x;
            }
        }
        return -1;
    }
    public int reverse(int x){
        int num=0;
        while(x!=0){
            int dig=x%10;
            num=num*10+dig;
            x/=10;
        }
        return num;
    }
}