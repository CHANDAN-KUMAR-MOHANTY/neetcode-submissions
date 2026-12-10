class Solution:
    def replaceElements(self, arr: List[int]) -> List[int]:
        n=len(arr)
        for i in range(n-1):
            mx=arr[i+1]
            for j in range(i+1,n):
                mx=max(arr[j],mx)
            arr[i]=mx
        
        arr[n-1]=-1
        return arr
            
