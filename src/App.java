
// Hélio Cassimiro de Souza Neto
// Matrícula: 1261940735

import java.util.Scanner;

public class App {
     public static void main(String[] args) throws Exception {
     Scanner scan = new Scanner(System.in);

     System.out.print("Digite um número: ");
     int num01 = scan.nextInt();

     int multiplicador = 1;
 
         while (multiplicador <= 10) {

             int tabuada = num01 * multiplicador;

             System.out.println(num01 + " x " + multiplicador + " = " + tabuada);

             multiplicador++;

             } 
             
     scan.close();    

 }
}
