/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.threadler;

import java.util.Scanner;

public class ThreadUyg {

    public static void main(String[] args) { 
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Thread sayisini giriniz: ");
        int threadSayisi = sc.nextInt();

        long baslangic1 = System.nanoTime();

        Thread t = new Thread(new derinlik(1,threadSayisi));
        t.start();
        try {
            t.join();
        } catch (Exception ex) {
            System.out.println("Hata:" + ex);
        }

        long bitis1 = System.nanoTime();

        System.out.println("Derinlik Oncelikli Sure:" + (bitis1 - baslangic1) + " nano saniye"); // ms cinsinden yazdır

        long baslangic2 = System.nanoTime();
        Thread x = new Thread(new genislikKok(threadSayisi));
        x.start();
        try {
            x.join();
        } catch (Exception ex) {
            System.out.println("Hata:" + ex);
        }
        long bitis2 = System.nanoTime();
        System.out.println("Genislik oncelikli sSure:" + (bitis2 - baslangic2) + " nano saniye"); // ms cinsinden yazdır

        long baslangic3 = System.nanoTime();

        Thread y = new Thread(new hibritKok(threadSayisi));
        y.start();

        try {
            y.join();
        } catch (Exception ex) {
            System.out.println("Hata:" + ex);
        }

        long bitis3 = System.nanoTime();
        System.out.println("Hibrit Sure:" + (bitis3 - baslangic3) + " nano saniye");
    }
}

/* YORUM
Derinlik Önce Yönteminde Threadler Zincirleme Yapıda olduğu İçin Paralellik Düşüktür Bu Yüzden Çalışma Süresi En yüksektir.

Genişlik Önce Yönteminde Paralellik Yüksektir Ama Thread Geçişi Maliyeti Arttırmaktadır.

Hibrit Yöntemde Genişlik Önce ve Derinlik Önce Yöntemleri Birlikte Kullanılarak Threadler Dengeli Dağıtılmıştır Bu Sayade Hem Paralellikten
Faydalanılmış Hem De Thread Yönetimi Optimize Edilmiştir.

Yapılan Testlerde Düşük Thread Sayısında Genişlik Önce Yöntemi Daha İyi Sonuç Vermiştir Ama
Yüksek Thread Sayısı Denendiğinde İse Hibrit Yöntem'in Çok Daha Etkili Olduğu Gözlemlenmiştir.

Sonuç Olarak MIMD Sistemlerde En Uygun Yöntem Problem Boyutu Ve İşlem Yoğunluğuna Göre Değişmektedir. 
Küçük Ölçekli İşlemlerde Genişlik Önce Yöntemi Daha Hızlı Sonuç Verebilirken Daha Büyük Ve Dengeli Yük Dağılımı Gerektiren Durumlarda 
Hibrit Yaklaşım Daha Verimli Oslmaktadır.

*/