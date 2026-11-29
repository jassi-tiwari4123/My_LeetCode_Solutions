class Solution {
    public int findMirrorException(int[] nums) {
        int n=nums.length;
        HashSet<Integer> hs=new HashSet<>();
        for(int x:nums){
            hs.add(x);
        }
        for(int x:hs){
            int temp=x;
            int num=0;
            while(temp!=0){
                int dig=temp%10;
                num=num*10+dig;
                temp/=10;
            }
            if(!hs.contains(num)){
                return x;
            }
        }
        return -1;
    }
}