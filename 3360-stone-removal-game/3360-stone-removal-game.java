class Solution {
    public boolean canAliceWin(int n) {
        int stones =10;
        boolean at = true;
        while(n>=stones){
            n-=stones;
            stones--;
            at = !at;
        }
        return !at;
    }
}