import java.util.Scanner;

public class Matriz{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        int[][] matriz3 = new int [3][3];

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.println("Digite o valor da matriz na linha [" + i + "] e na coluna [" + j + "]:");
                matriz3[i][j] = scan.nextInt();
            }
            System.out.println();
        }

        System.out.println("Agora vamos exibir a matriz:");
        for(int i = 0; i < matriz3.length; i++){
            for(int j = 0; j < matriz3.length; j++){
                System.out.print(matriz3[i][j] + " ");
            }
            System.out.println();
        }

        scan.close();
    }
}