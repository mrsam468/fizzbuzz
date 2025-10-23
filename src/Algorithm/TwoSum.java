package Algorithm;

import java.util.Arrays;

public class TwoSum {
    public static int[] twoSum(int[] num,int target){
       for(int i = 0;i<num.length;i++){
           for(int j =i+1;j<num.length;j++){
               if(num[i]+num[j]==target){
                   return new int[] {i,j};
               }
           }
       }
       return null;
    }
    public static void Main(String[] args){
        int[] nums ={3,4,2,0};

        System.out.println(Arrays.toString(TwoSum.twoSum(nums, 5)));
    }
}
