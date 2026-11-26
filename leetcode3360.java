
public class leetcode3360 {

    public static void main(String[] args) {
        Solution obj = new Solution();

        int n = 12;

        System.out.println(obj.canAliceWin(n));
    }

    static class Solution {
        public boolean canAliceWin(int n) {

            int remove = 10;
            boolean aliceTurn = true;

            while (n >= remove) {
                n -= remove;
                remove--;
                aliceTurn = !aliceTurn;
            }

            return !aliceTurn;
        }
    }
}
