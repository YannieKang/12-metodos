import java.util.Random;

public class Exercicio06 {
    public static void main(String[] args) {
        int[][] x = new int[3][3];
        int[] v;
        preencher(x);
        System.out.println("Dados armazenados na matriz");
        imprimir(x);
        v = retornar(x);
        System.out.println("\nMaior valor armazenado em cada linha");
        imprimir(v);

    }

    public static void preencher(int[][] x) {
        Random rd = new Random();
        for(int i = 0; i < x.length; i++){
            for (int j = 0; j < x[i].length; j++){
                x[i][j] = rd.nextInt(50);
            }

        }
    }

    public static void imprimir(int[][] x){
        for(int i = 0; i < x.length; i++){
            for (int j = 0; j < x[i].length; j++){
                System.out.print(x[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static int[] retornar(int[][] x){
        int[] maior = new int[x.length];
        for (int i = 0; i < x.length; i++){
            maior[i] = Integer.MIN_VALUE;
            for (int j = 0; j < x[i].length; j++){
                if (x[i][j] > maior[i]){
                    maior[i] = x[i][j];
                }
            }
        }
        return maior;
    }

    public static void imprimir(int[] v){
        for (int i : v){
            System.out.print(i + "\t");
        }
    }



}
