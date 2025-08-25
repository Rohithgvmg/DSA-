class Solution {
     static int getNextIndex(int index,int cur_dir,int[] nums){
           int n=nums.length;
           int next_index=(index+nums[index]%n+n)%n;
           int next_dir=nums[next_index]>0 ? 1 : -1;
           if(cur_dir!=next_dir || index==next_index){
                return -1;
           }
           return next_index;
     }
    public boolean circularArrayLoop(int[] nums) {
        int n=nums.length;
          Set<Integer> set=new HashSet<>();
          for(int i=0;i<n;i++){
               if(set.contains(i)){
                   continue;         }
                int cur_dir=nums[i]>0 ? 1 : -1;
                int slow=i;
                int fast=i;
                while(true){
                    set.add(slow);
                    set.add(fast);
                    slow=getNextIndex(slow,cur_dir,nums);
                    fast=getNextIndex(fast,cur_dir,nums);
                    if(slow==-1 || fast==-1){
                        break;
                    }
                    fast=getNextIndex(fast,cur_dir,nums);
                    if(fast==-1){
                        break;
                    }
                    if(fast==slow){
                        return true;
                    }
                }
          }
          return false;
    }

}
