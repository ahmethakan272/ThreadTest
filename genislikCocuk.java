/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.threadler;

/**
 *
 * @author Tyrex
 */
public class genislikCocuk implements Runnable {

    @Override
    public void run() {

        int toplam = 0;

        for (int i = 1; i <= 100; i++) {
            toplam = toplam + i;
        }

//        System.out.println("Toplam:" + toplam);
    }
}
