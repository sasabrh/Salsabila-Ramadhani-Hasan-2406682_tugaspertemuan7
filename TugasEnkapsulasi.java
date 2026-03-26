/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.enkapsulasijava;
import java.util.Scanner;

/**
 *
 * @author sasa
 */
public class TugasEnkapsulasi {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        LinearEquation persamaan = new LinearEquation();
        
        System.out.print("Masukkan nilai a: ");
        int inputA = input.nextInt();
        persamaan.setA(inputA);
       
        System.out.print("Masukkan nilai b: ");
        int inputB = input.nextInt();
        persamaan.setB(inputB);
        
        System.out.print("Masukkan nilai c: ");
        int inputC = input.nextInt();
        persamaan.setC(inputC);
        
        System.out.print("Masukkan nilai d: ");
        int inputD = input.nextInt();
        persamaan.setD(inputD);
        
        System.out.print("Masukkan nilai e: ");
        int inputE = input.nextInt();
        persamaan.setE(inputE);
        
        System.out.print("Masukkan nilai f: ");
        int inputF = input.nextInt();
        persamaan.setF(inputF);
        
        boolean bisa = persamaan.isSolvable();
        if(bisa){
            System.out.println(" ");
            System.out.println("Nilai untuk x adalah: " +persamaan.getX());
            System.out.println("Nilai untuk y adalah: " +persamaan.getY());
        } else {
            System.out.println(" ");
            System.out.println("Persamaan tidak memiliki solusi.");
        }
    }
}
