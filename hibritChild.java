/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.threadler;

/**
 *
 * @author Tyrex
 */
public class hibritChild implements Runnable {

    int seviye;
    int maxSeviye;

    public hibritChild(int seviye, int maxSeviye) {
        this.seviye = seviye;
        this.maxSeviye = maxSeviye;
    }

    @Override
    public void run() {
        int toplam = 0;

        for (int i = 0; i <= 100; i++) {
            toplam = toplam + i;
        }
//        System.out.println("Toplam:"+toplam);

        if (seviye < maxSeviye) {
            Thread child = new Thread(new hibritChild(seviye + 1, maxSeviye));
            child.start();

            try {
                child.join();
            } catch (Exception ex) {
                System.out.println("Hata: " + ex);
            }
        }

    }

}
