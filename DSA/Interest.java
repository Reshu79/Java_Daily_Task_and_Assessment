package my_trial.demo.DSA;

import java.util.HashSet;
import java.util.TreeSet;

public class Interest {
    public void mathod(){
        HashSet<Integer>set=new HashSet<>();
        TreeSet<Integer>ts=new TreeSet<>();
        int[] arr1={10,20,30,40,50,20};
        int[] arr2={20,40,60,80,20};
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        for(int k=0;k<arr2.length;k++){
            if(set.contains(arr2[k])){
                ts.add(arr2[k]);
            }
        }
        System.out.println(ts);

    }
    public static void main(String args[]){
        Interest i=new Interest();
        i.mathod();
    }
}
