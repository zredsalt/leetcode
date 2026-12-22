class Solution {
    public boolean isPalindrome(int x) {
        if(x < 0 || (x != 0 && x % 10 == 0 )) return false ;
        int copy = 0 ;
        while(x > copy){
            copy = copy * 10 + x % 10;
            x /= 10;
        }
        return x == copy || x== copy / 10;
    }
}