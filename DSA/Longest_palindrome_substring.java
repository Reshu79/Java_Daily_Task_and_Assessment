package my_trial.demo.DSA;

public class Longest_palindrome_substring {
    public static void main(String args[]){
        String str="madamaee";
        int start=0;
        int end =0;
        int longest_length=0;
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                String sub=str.substring(i,j);
                String rev="";
                for(int k=sub.length()-1;k>=0;k--){
                    rev=rev+sub.charAt(k);
                }
                if(sub.equals(rev)){
                    if(sub.length()>longest_length){
                        longest_length=sub.length();
                        start=i;
                        end=j;
                        System.out.println(end);
                    }
                }
            }
        }
        for(int y=start;y<end;y++){//why <end na i=0 j=5 substring(0,5) tha madam 0 to 4 edukko ehen(0,5) so end =5 nu irukko but we want upto 4 so <end ok kuddima
            System.out.print(str.charAt(y)+" ");
        }
    }
}
