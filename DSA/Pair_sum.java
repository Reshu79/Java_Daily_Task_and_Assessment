package my_trial.demo.DSA;

import java.util.HashMap;

public class Pair_sum {
    public void method(){
        HashMap<Integer,Integer>map=new HashMap<>();
        int[] arr={4,6,2,8,4,6,10};
        int target=12;
        int count=0;
        for(int i=0;i<arr.length;i++){
            int complement=target-arr[i];
            if(map.containsKey(complement)){
                System.out.println(complement+","+arr[i]);
                count++;
            }
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        System.out.println(count);
    }

    public static void main(String args[]){
        Pair_sum ps=new Pair_sum();
        ps.method();
    }

}
