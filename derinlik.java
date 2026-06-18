/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.threadler;

public class derinlik implements Runnable {

    private int seviye;
    private int threadSayisi;

    public derinlik(int seviye,int threadSayisi) {
        this.seviye = seviye;
        this.threadSayisi=threadSayisi;
    }

    @Override
    public void run() {
        int toplam = 0;

        for (int i = 1; i <= 100; i++) {
            toplam = toplam + i;
        }
//        System.out.println("Toplam:"+toplam);

        if (seviye < threadSayisi) { // seviye 30 olana kadar thread oluştur

            Thread child = new Thread(new derinlik(seviye + 1,threadSayisi));
            child.start();
            try {
                child.join();
            } catch (Exception ex) {
                System.out.println("Hata:" + ex);
            }
        }
    }
}
