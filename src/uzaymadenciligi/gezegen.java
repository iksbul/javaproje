package uzaymadenciligi;

import java.util.Scanner;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class gezegen {
    private final String isim;
    private final double mesafe;
    private final String madenTuru;
    private final double madenAgirligi;

    public gezegen(String isim, double mesafe, String madenTuru, double madenAgirligi) {
        this.isim = isim;
        this.mesafe = mesafe;
        this.madenTuru = madenTuru;
        this.madenAgirligi = madenAgirligi;

    }

    public String getIsim() {
        return isim;
    }

    public double getMesafe() {
        return mesafe;
    }

    public String getMadenTuru() {
        return madenTuru;
    }

    public double getMadenAgirligi() {
        return madenAgirligi;
    }

    public static void gorevBaslat(gezegen[] gezegenler, uzayIstasyon uzayIstasyon, Scanner sc){
        CountDownLatch gorevBitti = new CountDownLatch(1);
        if(uzayIstasyon.getAracSayisi()<=0){
            System.out.println("Görev yapacak araç yok!");
            return;
        }
            System.out.println("Göreve göndermek için geminizi seçin.\n");

            uzayIstasyon.aracGoruntule();
            int aracSecim = sc.nextInt();

            if (aracSecim < 1 || aracSecim > uzayIstasyon.getAracSayisi()) {
            System.out.println("Geçersiz araç seçimi!");
            return;
        }

            uzayAraci secilenArac= uzayIstasyon.getAraclar()[aracSecim-1];
            secilenArac.setGorevdeMi(true);


            System.out.println("Hangi gezegene göndermek istersiniz.\n");
            for(int j=0;j<gezegenler.length;j++){
                System.out.println(gezegenler[j].getIsim() +"-> " +
                        "Maden türü:"+ gezegenler[j].getMadenTuru()+" " +
                        "Mesafe: "+ gezegenler[j].getMesafe());
            }
            int gezegenSecim = sc.nextInt();
            gezegen secilenGezegen = uzayIstasyon.getGezegenler()[gezegenSecim-1];
        if(secilenArac.getYakitMiktari()<secilenGezegen.getMesafe()*2){
            System.out.println("Yeterince yakitiniz yok.");
            return;
        }





            double mesafe = secilenGezegen.getMesafe();
            double hiz = secilenArac.getHiz();

            int gidisSuresi = (int) Math.ceil(mesafe / hiz)/4;

            secilenArac.setGorevdeMi(true);

            System.out.println("Gemi yola çıktı!");


            AtomicInteger kalanGidis = new AtomicInteger(gidisSuresi);
            AtomicReference<ScheduledFuture<?>> gidisReferans = new AtomicReference<>();

            gidisReferans.set(uzayIstasyon.getZamanlayici().scheduleAtFixedRate(() -> {

                int kalan = kalanGidis.decrementAndGet();

                System.out.print("\rHedefe kalan süre: " + kalan + " saniye");

                if (kalan <= 0) {

                    gidisReferans.get().cancel(false);

                    System.out.println("\nGezegene ulaşıldı! Madencilik başladı.");

                    AtomicReference<ScheduledFuture<?>> madenReferans = new AtomicReference<>();

                    madenReferans.set(uzayIstasyon.getZamanlayici().scheduleAtFixedRate(() -> {

                        double maden = secilenGezegen.getMadenAgirligi();

                        if (!secilenArac.madenEkle(maden)) {

                            madenReferans.get().cancel(false);

                            System.out.println("\nGemi deposu doldu! Dönüş başlıyor.");

                            // DÖNÜŞ
                            AtomicInteger kalanDonus = new AtomicInteger(gidisSuresi);
                            AtomicReference<ScheduledFuture<?>> donusReferans = new AtomicReference<>();

                            donusReferans.set(uzayIstasyon.getZamanlayici().scheduleAtFixedRate(() -> {

                                int kalanSure = kalanDonus.decrementAndGet();

                                System.out.print("\rİstasyona kalan süre: " + kalanSure + " saniye");

                                if (kalanSure <= 0) {

                                    donusReferans.get().cancel(false);

                                    secilenArac.setGorevdeMi(false);

                                    System.out.println("\nGemi istasyona döndü!");
                                    secilenArac.setYakitMiktari(-2*secilenArac.getYakitMiktari());
                                    System.out.print("\rToplanan maden: " + secilenArac.getMadenMiktari()+ "/"+secilenArac.getDepoKapasitesi());
                                    uzayIstasyon.ekleIstasyonDepo(secilenArac.getMadenMiktari());
                                    secilenArac.setMadenMiktari(0);
                                    gorevBitti.countDown();

                                }

                            }, 1, 1, TimeUnit.SECONDS));

                        } else {

                            System.out.print("\rÇıkarılan: " + maden
                                    + " | Depodaki: " + secilenArac.getMadenMiktari()+"/"+secilenArac.getDepoKapasitesi());
                        }

                    }, 1, 1, TimeUnit.SECONDS));

                }

            }, 1, 1, TimeUnit.SECONDS));


        try {
            gorevBitti.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        }

    }



