package uzaymadenciligi;

import java.util.Scanner;

public class UzayIstasyon {
    private final UzayAraci[] Araclar;
    private int AracSayisi = 0;
    private final gezegen[] Gezegenler;

    public UzayIstasyon() {
        Araclar = new UzayAraci[10];

        Gezegenler = new gezegen[] {
                new gezegen("Mars", 25, "Demir", 50000),
                new gezegen("Venüs", 35, "Titanyum", 35000),
                new gezegen("Merkür", 15, "Nikel", 42000)
        };
    }

    public void AracGoruntule() {
        if (AracSayisi <= 0) {
            System.out.println("Hangarda araç yok.");
            return;
        }

        for (int i = 0; i < AracSayisi; i++) {
            System.out.println("Ad: " + Araclar[i].GetAd()
                    + " Model: " + Araclar[i].GetModel()
                    + " Görev Durumu: " + Araclar[i].GetGorevdeMi()
                    + " Depo: " + String.format("%.0f/%.0f",
                    Araclar[i].GetMadenMiktari(),
                    Araclar[i].GetDepoKapasitesi())
                    + " Yakıt Deposu: " + String.format("%.0f/%.0f",
                    Araclar[i].GetYakitMiktari(),
                    Araclar[i].GetYakitKapasitesi())
                    + "\n");
        }
    }

    public void AracSecimiVeIslemMenusu(Scanner sc) {
        if (AracSayisi == 0) {
            System.out.println("Seçilebilecek araç yok.");
            return;
        }

        System.out.println("İşlem yapmak istediğiniz aracın numarasını giriniz:");
        int aracSecim = sc.nextInt();

        if (aracSecim < 1 || aracSecim > AracSayisi) {
            System.out.println("Geçersiz araç numarası!");
            return;
        }

        UzayAraci secilenArac = Araclar[aracSecim - 1];

        System.out.println("\nSeçilen araç: " + secilenArac.GetAd()
                + " (" + secilenArac.GetModel() + ")");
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

                ---Maden Gemileri---
                -4-Maden Gemisi(MK1)---
                -5-Maden Gemisi(MK2)---
                -6-Maden Gemisi(MK3)---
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
            case 4: ModelAdi = "MG.MK1"; break;
            case 5: ModelAdi = "MG.MK2"; break;
            case 6: ModelAdi = "MG.MK3"; break;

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