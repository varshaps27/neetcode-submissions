class Solution {
    public int lengthOfLastWord(String s) {
        String[] arr=s.split(" ");
        int len=arr.length;
        String res=arr[len-1];
        return res.length();
    }
}