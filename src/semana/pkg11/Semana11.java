/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana.pkg11;

import java.util.Scanner;

/**
 *
 * @author jordy
 */
public class Semana11 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try ( // TODO code application logic here
                Scanner leer = new Scanner(System.in)) {
            int [][] numeros = new int [5][5];
            for (int i = 0; i < 5; i++) {
                for(int j = 0 ; j < 5; j++){
                    System.out.print("Ingrese el valor deseado en la posición de la 'fila' "+""+ i +" y la 'columna' "+ j +" ....");
                    numeros[i][j] = leer.nextInt();
                }
            }
            System.out.println("\n se agrego la matriz");
            for (int mat = 0 ; mat < 5; mat ++){
                for (int lis = 0; lis < 5; lis++){
                    System.out.print(numeros[mat][lis] + "\t");
                }
                System.out.println();
            }   }
    }
}


