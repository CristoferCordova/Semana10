/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana10;

/**
 *
 * @author Cristofer
 */
public class Semana10 {

    public static void main(String[] args) {
       // arreglo unidimencional
        int edades [] = new int [3];
        edades[0] = 20;
        edades[1] = 21;
        edades[2] = 22;
        System.out.println(java.util.Arrays.toString(edades));
        
        System.out.println("mediante la forma directa");
        int[] edades2 = {23, 24, 25};
        for (int x= 0; x < edades2.length; x++) {        
        System.out.print(edades2[x]+ " ");
    }
        
        // arreglo bidemencional
        System.out.println();
        System.out.println();
        System.out.println("arreglo bidemencional");
        int[][] edades3  = new int [3][3];
      for (int f =0; f < edades3.length; f++) {
          for (int c =0; c < edades3.length; c++) {
              edades3[f][c] = 1;  
              if (c==2){
                  edades3 [0][2] = 20;}
              System.out.print(edades3[f][c] + " ");
      }
              
              System.out.println();
      }
        
       System.out.println("Mediante la forma directa");
       
        int [][] edades4 = {{10, 11, 12}, {13, 14, 15}};
                edades4 [0][2] = 9;
                   
         for (int f = 0; f<edades4.length; f++) {
                for (int c = 0; c<3; c++) {
                    System.out.print(edades4[f][c]+ " ");
                }
                System.out.println();
         }
         // arreglo tridemencional
 
        String[][][] nombres = new String [2][2][2];
        for (int d = 0; d < nombres.length; d++) {
                   for (int f = 0; f < nombres.length; f++) {
                    for (int c = 0; c < nombres.length; c++) {
                    nombres [d][f][c] = "-";
        }
        }
        }
        
        for (int d = 0; d < nombres.length; d++) {
    for (int f = 0; f < nombres[d].length; f++) {
        for (int c = 0; c < nombres[d][f].length; c++) {
            System.out.println("nombres[" + d + "][" + f + "][" + c + "] = " + nombres[d][f][c]);
        }
    }
}
        
         
         
}}
