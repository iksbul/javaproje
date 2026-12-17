package uzaymadenciligi;

import java.util.Scanner;

public class UzayIstasyon {
    private final UzayAraci[] araclar;
    private int aracSayisi = 0;
    private final gezegen[] gezegenler;

    public UzayIstasyon() {
        araclar = new UzayAraci[10];

        gezegenler = new gezegen[] {
                new gezegen("Mars", 25, "Demir", 50000),
                new gezegen("Venüs", 35, "Titanyum", 35000),
                new gezegen("Merkür", 15, "Nikel", 42000)
        };
    }

    public void aracGoruntule() {
        if (aracSayisi <= 0) {
            System.out.println("Hangarda araç yok.");
            return;
        }

        for (int i = 0; i < aracSayisi; i++) {
            System.out.println("ad: " + araclar[i].getAd()
                    + " model: " + araclar[i].getModel()
                    + " Görev Durumu: " + araclar[i].getGorevdeMi()
                    + " Depo: " + String.format("%.0f/%.0f",
                    araclar[i].getMadenMiktari(),
                    araclar[i].getDepoKapasitesi())
                    + " Yakıt Deposu: " + String.format("%.0f/%.0f",
                    araclar[i].getYakitMiktari(),
                    araclar[i].getYakitKapasitesi())
                    + "\n");
        }
    }

    public void aracSecimiVeIslemMenusu(Scanner sc) {
        if (aracSayisi == 0) {
            System.out.println("Seçilebilecek araç yok.");
            return;
        }

        System.out.println("İşlem yapmak istediğiniz aracın numarasını giriniz:");
        int aracSecim = sc.nextInt();

        if (aracSecim < 1 || aracSecim > aracSayisi) {
            System.out.println("Geçersiz araç numarası!");
            return;
        }

        UzayAraci secilenArac = araclar[aracSecim - 1];

        System.out.println("\nSeçilen araç: " + secilenArac.getAd()
                + " (" + secilenArac.getModel() + ")");
        System.out.println("""
                --- ARAÇ İŞLEMLERİ ---
                1-) Yakıt al.
                2-) Göreve gönder.
                3-) Deposunu boşalt.
                4-) İşlem yapmadan geri dön.
                """);

        System.out.println("Yapmak istediğiniz işlemi seçiniz:");
        int islemSecim = sc.nextInt();

        switch (islemSecim) {
            case 1:
                System.out.println("Seçilen araca yakıt alma ekranı açılıyor...");
                break;
            case 2:
                System.out.println("Seçilen araç göreve gönderme ekranı açılıyor...");
                break;
            case 3:
                System.out.println("Seçilen aracın deposunu boşaltma ekranı açılıyor...");
                break;
            case 4:
                System.out.println("Araç üzerinde işlem yapılmadı.");
                break;
            default:
                System.out.println("Geçersiz işlem seçimi!");
                break;
        }
    }

    public void aracEkle() {
        if (aracSayisi >= araclar.length) {
            System.out.println("Hangar dolu! Daha fazla araç ekleyemezsiniz.");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("Ekleyeceğiniz aracın ismini giriniz:");
        String ad = sc.nextLine();

        System.out.println("""
                Ekleyeceğiniz aracın modelini seçiniz.
                ---Taşıma Gemileri---
                -1-Taşıma Gemisi(MK1)---
                -2-Taşıma Gemisi(MK2)---
                -3-Taşıma Gemisi(MK3)---

                ---Maden Gemileri---
                -4-Maden Gemisi(MK1)---
                -5-Maden Gemisi(MK2)---
                -6-Maden Gemisi(MK3)---
                """);

        int secim = sc.nextInt();

        String modelAdi = "";
        double depoKapasitesi=0;
        double hiz=0;
        double yakitMiktari=0;
        double yakitKapasitesi=1000;
        switch (secim) {
            case 1: modelAdi = "TG.MK1"; break;
            case 2: modelAdi = "TG.MK2"; break;
            case 3: modelAdi = "TG.MK3"; break;
            case 4: modelAdi = "MG.MK1"; break;
            case 5: modelAdi = "MG.MK2"; break;
            case 6: modelAdi = "MG.MK3"; break;

            default:
                System.out.println("Geçersiz model seçimi!");
                return;
        }

        switch (modelAdi) {
            case "TG.MK1":
                depoKapasitesi=2000;
                hiz=10;
                break;
            case "TG.MK2":
                depoKapasitesi=4000;
                hiz=15;
                break;
            case "TG.MK3":
                depoKapasitesi=10000;
                hiz=20;
                break;
            case "MG.MK1":
                depoKapasitesi=1000;
                hiz=30;
                break;
            case "MG.MK2":
                depoKapasitesi=1200;
                hiz=40;
                break;
            case "MG.MK3":
                depoKapasitesi=1300;
                hiz=50;
                break;

            default:
                System.out.println("Geçersiz model seçimi!");
                return;
        }

        araclar[aracSayisi] = new UzayAraci(modelAdi,ad,depoKapasitesi,yakitMiktari,hiz,false,yakitKapasitesi);
        aracSayisi++;

        System.out.println("Araç başarıyla eklendi!");
    }
}