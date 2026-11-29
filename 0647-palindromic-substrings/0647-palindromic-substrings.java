class Solution {
    public boolean checkPalindrome(String s, int i, int j){
       
        while(i < j){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(j);
            if(ch1 != ch2){
               return false;
            }else{
               i++;
               j--;
            }
        }
        return true;
    }
    public int countSubstrings(String s) {
        int n = s.length();
        int count = 0;
        for(int i = 0; i< n; i++){
            for(int j = i; j< n; j++){
                    if(checkPalindrome(s,i,j)){
                        count++;
                    }
                }
        }  return count;
    }
}