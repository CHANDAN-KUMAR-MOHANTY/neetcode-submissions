class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        res=defaultdict(list)

        for string in strs:
            x="".join(sorted(string))
            res[x].append(string)

        c=list(res.values())
        return c
            

        