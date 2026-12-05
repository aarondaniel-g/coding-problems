class Solution:
    def gcdOfOddEvenSums(self, n: int) -> int:
        odd=0
        even=0
        for i in range(1,(n*2)+1):
            if i%2==0:
                odd+=i
            else:
                even+=i
        gcd=1
        for j in range(1,min(odd,even)+1):
            if odd%j==0 and even%j==0:
                gcd=j
        return gcd