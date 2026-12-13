class Solution {
    public String replaceDigits(String s) {
        String ans = "";

        for(int i=0;i<s.length();i++){
            if(i%2==0) ans += s.charAt(i);
            else {
                char temp1 = s.charAt(i-1);
                int temp2 = s.charAt(i)-'0';
                char toAdd = (char) (temp1 + temp2);
                ans += toAdd;
                // System.out.println(toAdd);
            }
        }

        return ans;
    }
}