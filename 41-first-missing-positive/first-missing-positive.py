class Solution:
    def firstMissingPositive(self, nums: list[int]) -> int:
      arr=[i for i in nums if i>0]
      arr.sort()
      target=1
      for n in arr:
        if n==target:
            target+=1
        elif n>target:
            return target
      return target         