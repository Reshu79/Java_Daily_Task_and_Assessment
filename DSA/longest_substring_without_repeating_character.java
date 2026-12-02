package my_trial.demo.DSA;

import java.util.ArrayList;

public class longest_substring_without_repeating_character {
    public void method(){
        String str="abcbacdcabac";
        int index=0;
        ArrayList<Character>list=new ArrayList<>();
        for(int i=0;i<str.length();i++){
            while(list.contains(str.charAt(i))){
                list.remove(0);//no need to increment of index for arraylist

            }
            list.add(str.charAt(i));
        }
        System.out.println(list.size());
        System.out.println(list);
    }
    public static void main(String args[]){
        longest_substring_without_repeating_character lswrc=new longest_substring_without_repeating_character();
        lswrc.method();
    }
}
