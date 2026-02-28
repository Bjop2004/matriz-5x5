/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana11matriz5x5;

/**
 *
 * @author User
 */
import java.util.Scanner;

public class Semana11Matriz5x5 {
    

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        //Crear la matriz 5x5
       int [] [] matriz = new int[5][5];
       //Ingreso de datos de la matriz por consola
       for (int i = 0; i < 5; i++){
           for (int j = 0; j < 5; j++){
               System.out.print("Ingrese un numero para la posicion [" + i + "][" + j + ":");
               matriz[i][j] = sc.nextInt();
           }
       }
               //Mostar matriz por consola
               System.out.println("\nMatriz ingresada:");
               for (int i = 0; i < 5; i++){
                   for (int j = 0; j < 5; j++){
                    System.out.print(matriz[i][j] + "\t");
                   }
                   System.out.println();//Slato de linea al terminar cada fila
               }
               sc.close(); 
    }    
  }

