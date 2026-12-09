package Recursion;

public class ReduceNumtToZero {
    public static void main(String[] args) {
        int num = 123;
       int ans = find(num);
        System.out.println(ans);
    }
    static int q = 0;
    static int count = 0;
    static int find(int num){
        int count = 0;
        while(num > 0){
            if(num % 2 == 0){
                count++;

            }
            if(num /2 != 0){
                int q = num /2;
                return helper(q) ;
            }

        }
        return count;
    }
    static int helper(int q){
        count++;
        q = q-1;
        return q;
    }
}
