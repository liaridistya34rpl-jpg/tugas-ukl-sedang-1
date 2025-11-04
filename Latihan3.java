/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.latihan3;

/**
 *
 * @author LOQ 11
 */import java.util.Scanner;
public class Latihan3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan bulat positif: ");
        int n = input.nextInt();

        int hasil = 1;  // nilai awal faktorial

        for (int i = 1; i <= n; i++) {
            hasil = hasil * i;  // kalikan bertahap
        }

        System.out.println("Faktorial dari " + n + " adalah: " + hasil);
    }
}
