package uzaymadenciligi;

import java.util.Scanner;

public class UzayIstasyon {
    private final UzayAraci[] Araclar;
    private int AracSayisi = 0;

    public UzayIstasyon() {
        Araclar = new UzayAraci[10];
    }

    public void AracGoruntule() {
        if (AracSayisi <= 0) {
            System.out.println("Hangarda araç yok.");
            return;
        }

        for (int i = 0; i < AracSayisi; i++) {
            System.out.println("Ad:" + Araclar[i].GetAd()
                    + " Model:" + Araclar[i].GetModel()
                    + " Görev Durumu:" + Araclar[i].GetGorevdeMi()
                    + "\n");
        }
    }

    public void AracEkle() {
        if (AracSayisi >= Araclar.length) {
            System.out.println("Hangar dolu! Daha fazla araç ekleyemezsiniz.");
            return;
        }

        Scanner Sc = new Scanner(System.in);

        System.out.println("Ekleyeceğiniz aracın ismini giriniz:");
        String Ad = Sc.nextLine();

        System.out.println("""
                Ekleyeceğiniz aracın modelini seçiniz.
                ---Taşıma Gemileri---
                -1-Taşıma Gemisi(MK1)---
                -2-Taşıma Gemisi(MK2)---
                -3-Taşıma Gemisi(MK3)---

                ---Keşif Gemileri---
                -4-Keşif Gemisi(MK1)---
                -5-Keşif Gemisi(MK2)---
                -6-Keşif Gemisi(MK3)---

                ---Maden Gemileri---
                -7-Maden Gemisi(MK1)---
                -8-Maden Gemisi(MK2)---
                -9-Maden Gemisi(MK3)---
                """);

        int Secim = Sc.nextInt();

        String ModelAdi = "";
        double DepoKapasitesi=0;
        double Hiz=0;
        double YakitMiktari=0;
        double yakitKapasitesi=1000;
        switch (Secim) {
            case 1: ModelAdi = "TG.MK1"; break;
            case 2: ModelAdi = "TG.MK2"; break;
            case 3: ModelAdi = "TG.MK3"; break;
            case 4: ModelAdi = "KG.MK1"; break;
            case 5: ModelAdi = "KG.MK2"; break;
            case 6: ModelAdi = "KG.MK3"; break;
            case 7: ModelAdi = "MG.MK1"; break;
            case 8: ModelAdi = "MG.MK2"; break;
            case 9: ModelAdi = "MG.MK3"; break;

            default:
                System.out.println("Geçersiz model seçimi!");
                return;
        }

        switch (ModelAdi) {
            case "TG.MK1":
                DepoKapasitesi=2000;
                Hiz=10;
                break;
            case "TG.MK2":
                DepoKapasitesi=4000;
                Hiz=15;
                break;
            case "TG.MK3":
                DepoKapasitesi=10000;
                Hiz=20;
                break;
            case "KG.MK1":
                DepoKapasitesi=300;
                Hiz=50;
                break;
            case "KG.MK2":
                DepoKapasitesi=400;
                Hiz=70;
                break;
            case "KG.MK3":
                DepoKapasitesi=500;
                Hiz=100;
                break;
            case "MG.MK1":
                DepoKapasitesi=1000;
                Hiz=30;
                break;
            case "MG.MK2":
                DepoKapasitesi=1200;
                Hiz=40;
                break;
            case "MG.MK3":
                DepoKapasitesi=1300;
                Hiz=50;
                break;

            default:
                System.out.println("Geçersiz model seçimi!");
                return;
        }

        Araclar[AracSayisi] = new UzayAraci(ModelAdi,Ad,DepoKapasitesi,YakitMiktari,Hiz,false,yakitKapasitesi);
        AracSayisi++;

        System.out.println("Araç başarıyla eklendi!");
    }
}