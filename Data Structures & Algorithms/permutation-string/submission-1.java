class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int[] freq1=new int[26];
        int[] freq2=new int[26];
        for(int i=0;i<s1.length();i++) {
            freq1[s1.charAt(i)-'a']++;
        }
        int left=0;
        int len=s1.length();
        for(int i=0;i<s2.length();i++) {
            freq2[s2.charAt(i)-'a']++;
            if(i >= len) {
                freq2[s2.charAt(i-len)-'a']--;
            }
            if(isSame(freq1,freq2)) return true;
        }
        return false;
    }
    public boolean isSame(int[] fre1,int[] fre2) {
        for(int i=0;i<26;i++) {
            if(fre1[i]!=fre2[i]) return false;
        }
        return true;
    }
}
