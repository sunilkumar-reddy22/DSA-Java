package Recursion;

public class numberOfSteps {
    public static void main(String[] args) {
        int num = 8;
      int ans =  step1(num);
        System.out.println(ans);
    }
    static int step1(int num){
        return helper(num,0);
    }
    static int helper(int num , int steps){
        if(num == 0){
            return steps;
        }
        if(num % 2 == 0){
            return helper(num /2 , steps+1);
        }
        return helper(num -1,steps+1);
    }
}
