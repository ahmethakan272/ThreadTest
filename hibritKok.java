/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.threadler;

/**
 *
 * @author Tyrex
 */
public class hibritKok implements Runnable {

    private int threadSayisi;

    public hibritKok(int threadSayisi) {
        this.threadSayisi = threadSayisi;
    }

    @Override
    public void run() {

        int toplam = 0;

        for (int i = 0; i <= 100; i++) {
            toplam += i;
        }

        // kök thread'i dahil etme 
        int genislik = (int) Math.sqrt(threadSayisi-1);
        int derinlik = (threadSayisi-1) / genislik;
        int kalan=(threadSayisi-1) % genislik;
        
        int[] derinlikler = new int[genislik]; // her genişlik için ayrı derinlik tut
        
        for (int i = 0; i < genislik; i++) { // tüm hepsine derinlik ata
            derinlikler[i] = derinlik;
        }

        
        // kalan threadleri dengeli dağıt
        for (int i = 0; i < kalan; i++) {
            derinlikler[i]++; //i. elemanın değerini 1 arttır
        }
        
        
       // System.out.println("genislik:"+genislik);
       // System.out.println("derinlik:"+derinlik);

       // Threadleri Oluştur
        Thread[] threadler = new Thread[genislik];

        for (int i = 0; i < genislik; i++) {
            threadler[i] = new Thread( new hibritChild(1, derinlikler[i]));
            threadler[i].start();
        }

        // Join'leri yap
        for (int i = 0; i < genislik; i++) {
            try {
                threadler[i].join();
            } catch (Exception ex) {
                System.out.println("Hata:"+ex);
            }
        }
    }
    
}
