package my_trial.demo.DSA;

public class Anagram {
    public static void main(String args[]){
        String str1="listen";
        char[] ch1=str1.toCharArray();
        String str2="silents";
        char[] ch2=str2.toCharArray();
        for(int i=0;i<ch1.length-1;i++) {
            for(int j=0;j<ch1.length-1;j++){
            if (ch1[j] < ch1[j + 1]) {
                char temp = ch1[j];
                ch1[j] = ch1[j + 1];
                ch1[j+ 1] = temp;
            }
        }
        }
        for(int j=0;j<ch2.length-1;j++){
            for(int y=0;y<ch2.length-1;y++) {
                if (ch2[y] < ch2[y + 1]) {
                    char temp1 = ch2[y];
                    ch2[y] = ch2[y+ 1];
                    ch2[y + 1] = temp1;
                }
            }
        }
        String tri1=new String(ch1);
        String tri2=new String(ch2);
        if(tri1.equals(tri2)){
            System.out.println("Anagram");
        }
        else{
            System.out.println("Not a Anagram");
        }
    }
}
