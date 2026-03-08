import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int[][] matrix = new int[3][3];

        System.out.println("Enter 9 numbers : ");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        System.out.println("\n------Matrix operation-----");

        System.out.println("Matrix grid: ");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("\nRow sums: ");
        for ( int i=0;i<3;i++){
            int rowSum = 0;
            for ( int j=0;j<3;j++){
                rowSum += matrix[i][j];
            }
            System.out.println("Sum of all element: "+rowSum);

        }
        System.out.println("\nColumn sums: ");
        for ( int j=0;j<3;j++){
            int colSum = 0;
            for ( int i=0;i<3;i++){
                colSum += matrix[i][j];
            }
            System.out.println("Sum of all Columns: "+colSum);

        }
        int max=matrix[0][0];
        for (int[] row : matrix){
            for(int val:row){
                if(val>max){
                    max=val;
                }
            }
        }
        System.out.println("Maximum/Largest element : "+max);

        sc.close();
        
    }
}