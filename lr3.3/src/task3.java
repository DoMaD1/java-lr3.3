import java.util.Random;
void main() {
    Random rnd = new Random();
    int res = 0;
    int res1 = 1;
    int row = 5;
    int column = 6;
    int[][] matrix = new int[row][column];
    int Z = 2;
    for (int i = 0; i < row; i++){
        for (int j = 0; j < column;j++){
            matrix[i][j] = rnd.nextInt(20) - 10;
            System.out.printf("%4d", matrix[i][j]);
        }
        System.out.println();
    }
    for (int i = 0; i < row; i++){
        for (int j = 0; j < column;j++){
            if (matrix[i][j] > Z){
                res++;
            }
        }
        System.out.println("У " + i + " ряду " + res + " елементів більших за " + Z);
        res = 0;
    }
    for (int i = 0; i < row; i++){
        for (int j = 0; j < column;j++){
            if (matrix[i][j] < 0){
                res1 *= matrix[i][j];
            }
        }
    }
    System.out.print("Добуток від'ємних елементів матриці: " + res1);
}