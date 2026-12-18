
package uzaymadenciligi;

import java.util.Scanner;

public class Arayuz {

    public static void ui(uzayIstasyon uzayistasyon1) {

        gezegen[] gezegenler = uzayistasyon1.getGezegenler();
        Scanner sc = uzayIstasyon.sc;

        int secim = -1;

        while (secim != 7) {

            System.out.println(
                    """
                            
                            -------------------------
                            -UZAY MADENCİLİĞİ PANELİ-
                            -------------------------
                            
                             1-)Araçları görüntüle.
                             2-)Depoyu görüntüle.
                             3-)Maden görevi başlat.
                             4-)Yeni araç ekle.
                             5-)Gezegenleri görüntüle.
                             6-)Maden sat.
                             7-)Çıkış yap."""
            );

            secim = sc.nextInt();

            switch (secim) {

                case 1:
                    System.out.println("Araçlar görüntüleniyor!");
                    uzayistasyon1.aracGoruntule();
                    uzayistasyon1.aracSecimiVeIslemMenusu();
                    break;

                case 2:
                    System.out.println("Depo görüntüleniyor!");
                    System.out.println("Depoda " +
                            uzayistasyon1.getIstasyonDepo() +
                            " ton maden bulunuyor.");
                    break;

                case 3:
                    System.out.println("Yeni maden görevi başlatın!");
                    gezegen.gorevBaslat(
                            gezegenler, uzayistasyon1, sc
                    );
                    break;

                case 4:
                    System.out.println("Yeni araç ekleyin!");
                    uzayistasyon1.aracEkle();
                    break;

                case 5:
                    System.out.println("Gezegenler görüntüleniyor!");
                    System.out.println("Gezegenler:\n");

                    for (int j = 0; j < gezegenler.length; j++) {
                        System.out.println(
                                gezegenler[j].getIsim() + " -> " +
                                        "Maden türü: " + gezegenler[j].getMadenTuru() + " " +
                                        "Mesafe: " + gezegenler[j].getMesafe()
                        );
                    }
                    break;

                case 6:
                    if(uzayistasyon1.getIstasyonDepo()==0){
                        System.out.println("Deponuz boş.");
                    }
                    else{
                        uzayistasyon1.setPara(uzayistasyon1.getIstasyonDepo()/5);
                        uzayistasyon1.setIstasyonDepo(0);
                    }
                    break;

                case 7:
                    System.out.println("Programdan çıkılıyor...");
                    break;

                default:
                    System.out.println("Geçersiz işlem!");
                    break;
            }
        }
    }
}
