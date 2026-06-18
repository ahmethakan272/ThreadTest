/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.threadler;

import java.util.ArrayList;

/**
 *
 * @author Tyrex
 */
public class genislikKok implements Runnable { 
    
    private int threadSayisi;

    public genislikKok(int threadSayisi) {
        this.threadSayisi = threadSayisi;
    }
    
    

    @Override
    public void run() {

        // Kök thread işi
        int toplam = 0;

        for (int i = 1; i <= 100; i++) {
            toplam =toplam+i;
        }

//        System.out.println("Kök Toplam = " + toplam);
        Thread[] threadler = new Thread[threadSayisi-1];

        // 29 çocuk thread oluştur
        for (int i = 0; i < threadSayisi-1; i++) {
            threadler[i] = new Thread(new genislikCocuk());
            threadler[i].start();
        }

        for (int i = 0; i < threadSayisi-1; i++) {
            try {
                threadler[i].join();
            } catch (Exception ex) {
                System.out.println("Hata:" + ex);
            }
        }
    }
}
