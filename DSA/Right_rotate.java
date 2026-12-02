package my_trial.demo.DSA;

public class Right_rotate {
    public void method1_missingNumber(){
        int[] arr={1,2,4,5,6};
        int sum1=0;
        for(int i=0;i<arr.length;i++){
            sum1+=arr[i];
        }
        int n=arr.length+1;
        n=n*(n+1)/2;
        int totalSum=n-sum1;
        System.out.println();
        System.out.println("Missing number is:"+totalSum);

    }
    public static void main (String args[]){
        int[] arr={1,2,3,4,5,6,7};
        int k=3;
        int last=0;
        for(int i=1;i<=k;i++){
            last=arr[arr.length-1];
            for(int j=arr.length-1;j>0;j--){
//                last=arr[arr.length-1];inga pooda every j loop uh value mariro so put in outside
                arr[j]=arr[j-1];
            }
            arr[0]=last;
        }
        for(int value:arr){
            System.out.print(value+" ");
        }

        Right_rotate rr=new Right_rotate();
        rr.method1_missingNumber();
    }
}
