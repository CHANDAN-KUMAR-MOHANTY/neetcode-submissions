class Solution:
    def trap(self, heights: List[int]) -> int:
        n=len(heights)
        left=[0]*n
        right=[0]*n

        left[0]=heights[0]
        for i in range(1,n):
            left[i]=max(heights[i],left[i-1])


        right[n-1]=heights[n-1]
        for i in range(n-2,-1,-1):
            right[i]=max(heights[i],right[i+1])

        ans=0
        for i in range(n):
            water=min(right[i],left[i])-heights[i]
            ans+=water
        return ans
    