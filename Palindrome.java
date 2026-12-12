class Palindrome {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        else{
            int original = x;
            int rev = 0;
            while(original>0){
                int digit = original%10;
                rev = rev*10 + digit;
                original = original/10;
            }
            if(rev == x){
                return true;
            }
            else{
                return false;
            }
        }
    }
}