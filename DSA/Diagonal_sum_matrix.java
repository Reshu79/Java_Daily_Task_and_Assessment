package my_trial.demo.DSA;

public class Diagonal_sum_matrix {
    public void transpose(){
        int[][] matrix={{1,2,3},{4,5,6},{7,8,9}};
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix.length;j++){
                System.out.print(matrix[j][i]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        int[][] matrix={{1,2,3},{4,5,6},{7,8,9}};
        int num=2;
        int primary=0;
        int secondary=0;
        for(int i=0;i<matrix.length;i++){
            primary+=matrix[i][i];
            secondary+=matrix[i][num];
            num--;
        }

        System.out.println(primary);
        System.out.println(secondary);

        Diagonal_sum_matrix dsm=new Diagonal_sum_matrix();
        dsm.transpose();

    }
}
