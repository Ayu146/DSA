class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int num = x;
        int revNum = 0;
        
        while(num>0){
            int r = num%10;
            revNum=revNum*10+r;
            num=num/10;
        }
        if(revNum == x){
            return true;
        }
        else{
            return false;
        }
        
    }
    public static void main(String[] args){
        Solution s = new Solution();
        int x = 121;
        if(s.isPalindrome(x) == true){
            System.out.println(x + " is Palindrome number");
        }
        else{
            System.out.println(x + " is NOT a Palindrome number");
        }
    }
}