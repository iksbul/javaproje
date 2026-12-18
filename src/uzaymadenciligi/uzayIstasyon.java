package uzaymadenciligi;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ScheduledExecutorService;

public class uzayIstasyon {
    private final uzayAraci[] araclar;
    private int aracSayisi = 0;
    private final gezegen[] gezegenler;
    private int para=1000;
    private double anaDepo=0;
    private static Scanner sc = new Scanner(System.in);

    private final ScheduledExecutorService zamanlayici =
            Executors.newScheduledThreadPool(1);

    public ScheduledExecutorService getZamanlayici() {
        return zamanlayici;
    }

    public gezegen[] getGezegenler() {
        return gezegenler;
    }

    public int getAracSayisi() {
        return aracSayisi;
    }

    public uzayAraci[] getAraclar() {
        return araclar;
    }

    public double getPara() {
        return para;
    }

    public void setPara(double para) {
        this.para += para;
    }

    public uzayIstasyon(uzayAraci[] araclar, int aracSayisi, gezegen[] gezegenler, int para) {
        this.araclar = araclar;
        this.aracSayisi = aracSayisi;
        this.gezegenler = gezegenler;
        this.para = para;
    }

    public uzayIstasyon() {
        araclar = new uzayAraci[10];

        gezegenler = new gezegen[] {
                new gezegen("Mars", 250, "Demir", 50),
                new gezegen("Venüs", 350, "Titanyum", 35),
                new gezegen("Merkür", 150, "Nikel", 42)
        };
    }

    public void aracGoruntule()  {


        for (int i = 0; i < aracSayisi; i++) {
            System.out.println((i+1)+"-Ad:" + araclar[i].getAd()
                    + " \nModel:" + araclar[i].getModel()
                    + " \nGörev Durumu:" + araclar[i].getGorevdeMi()
                    + " \nDepo:" + String.format("%.0f/%.0f", araclar[i].getMadenMiktari(), araclar[i].getDepoKapasitesi())
                    + " \nYakıt Deposu:" + String.format("%.0f/%.0f",
                    araclar[i].getYakitMiktari(),
                    araclar[i].getYakitKapasitesi())
                    + "\n------------------------");
        }
    }

    public void aracSecimiVeIslemMenusu() {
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

        uzayAraci secilenArac = araclar[aracSecim - 1];

        System.out.println("\nSeçilen araç: " + secilenArac.getAd()
                + " (" + secilenArac.getModel() + ")"+" \nDepo:" + String.format("%.0f/%.0f", secilenArac.getMadenMiktari(), secilenArac.getDepoKapasitesi())
                + " \nYakıt Deposu:" + String.format("%.0f/%.0f",
                secilenArac.getYakitMiktari(),
                secilenArac.getYakitKapasitesi()));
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
                yakitSatinAl(secilenArac);
                break;
            case 2:
                System.out.println("Seçilen araç göreve gönderme ekranı açılıyor...");
                gezegen.görevBaslat(getGezegenler(),this,sc);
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

        araclar[aracSayisi] = new uzayAraci(
                modelAdi,ad,depoKapasitesi,yakitMiktari,
                hiz,false,yakitKapasitesi);
        aracSayisi++;

        System.out.println("Araç başarıyla eklendi!");
    }

    public void yakitSatinAl(uzayAraci arac){

        System.out.println("Ne kadar yakıt satin almak istersiniz?--("+ para +"$)\n" +
                            "1-100L---200$\n" +
                            "2-200L---350$\n" +
                            "3-400L---500$\n");
        int secim = sc.nextInt();
          switch (secim){
            case 1:
                if(arac.getDepoKapasitesi()-arac.getYakitMiktari()>=100 && para>=200){
                    arac.setYakitMiktari(100);
                    setPara(-200);
                    System.out.println("100L yakit alindi!");
                    break;
                }
                System.out.println("İşlem başarısız. Lütfen paranızı ve kapasitenizi kontrol ediniz!");
                break;
            case 2:
                if(arac.getDepoKapasitesi()-arac.getYakitMiktari()>=200 && para>=350){
                    arac.setYakitMiktari(200);
                    setPara(-350);
                    System.out.println("200L yakit alindi!");
                    break;
                }
                System.out.println("İşlem başarısız. Lütfen paranızı ve kapasitenizi kontrol ediniz!");
                break;
            case 3:
                if(arac.getDepoKapasitesi()-arac.getYakitMiktari()>=400 && para>=500){
                    arac.setYakitMiktari(400);
                    setPara(-500);
                    System.out.println("400L yakit alindi!");
                    break;
                }
                System.out.println("İşlem başarısız. Lütfen paranızı ve kapasitenizi kontrol ediniz!");
                break;

        }

    }

}
