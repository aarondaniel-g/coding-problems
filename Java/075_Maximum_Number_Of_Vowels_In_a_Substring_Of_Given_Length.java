class Solution {
    public int maxVowels(String s, int k) {
        int vow=0;
        int l=0,r=0;
        int maxlen=0;
        int n=s.length();
        while(r<n){
            char ch=s.charAt(r);
            if("aeiouAEIOU".indexOf(ch)!=-1)vow++;
            while(r-l+1>k){
                if("aeiouAEIOU".indexOf(s.charAt(l))!=-1)vow--;
                l++;
            }
            maxlen=Math.max(vow,maxlen);
            r++;
        }
        return maxlen;
    }
}