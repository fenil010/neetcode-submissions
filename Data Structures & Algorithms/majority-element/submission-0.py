class Solution:
    def majorityElement(self, nums: List[int]) -> int:
        num,count=None,0
        for i in nums:
            if(count==0):
                num=i
            count+=1  if i==num else -1
        return num